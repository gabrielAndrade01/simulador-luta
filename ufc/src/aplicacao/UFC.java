package aplicacao;

import entidades.Lutador;
import servicos.UfcService;
import java.util.Scanner;

public class UFC {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UfcService service = new UfcService();
        String opcao = "";

        while (!opcao.equals("5")) {
            exibirMenu();
            System.out.print("Opção: ");
            opcao = sc.nextLine();

            switch (opcao) {
                case "1":
                    cadastrarLutadorFluxo(sc, service);
                    break;
                case "2":
                    listarLutadoresFluxo(service);
                    break;
                case "3":
                    lutarSozinhoFluxo(sc, service);
                    break;
                case "4":
                    lutaMultiplayerFluxo(sc, service);
                    break;
                case "5":
                    System.out.println("Encerrando... até a próxima luta!");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        }
        sc.close();
    }

    private static void exibirMenu() {
        System.out.println("\n------ Menu de opções ------");
        System.out.println("1 - Cadastrar lutador");
        System.out.println("2 - Listar lutadores");
        System.out.println("3 - Lute");
        System.out.println("4 - Luta entre lutadores");
        System.out.println("5 - Sair");
    }

    private static void cadastrarLutadorFluxo(Scanner sc, UfcService service) {
        System.out.print("Digite o nome do lutador: ");
        String nome = sc.nextLine();

        System.out.print("Agora, digite sua idade: ");
        int idade = sc.nextInt();
        sc.nextLine();

        System.out.print("País de origem: ");
        String nacionalidade = sc.nextLine();

        System.out.print("Peso: ");
        float peso = sc.nextFloat();

        System.out.print("Altura: ");
        float altura = sc.nextFloat();
        sc.nextLine();

        Lutador novo = new Lutador(nome, nacionalidade, idade, altura, peso, 0, 0, 0);

        if (service.cadastrarLutador(novo)) {
            System.out.println("Lutador cadastrado com sucesso!");
            novo.status();
        } else {
            System.out.println("Não é possível cadastrar um lutador com esse peso.");
        }
    }

    private static void listarLutadoresFluxo(UfcService service) {
        if (service.estaVazio()) {
            System.out.println("Nenhum lutador cadastrado ainda.");
            return;
        }
        for (int i = 0; i < service.quantidadeLutadores(); i++) {
            System.out.println("\nLutador nº " + (i + 1));
            service.obterLutador(i).status();
        }
    }

    private static void lutarSozinhoFluxo(Scanner sc, UfcService service) {
        if (service.estaVazio()) {
            System.out.println("Cadastre pelo menos um lutador primeiro.");
            return;
        }

        exibirListaResumida(service);
        System.out.print("Número do lutador: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha < 1 || escolha > service.quantidadeLutadores()) {
            System.out.println("Lutador inválido.");
        } else {
            service.realizarLutaUnica(escolha - 1);
        }
    }

    private static void lutaMultiplayerFluxo(Scanner sc, UfcService service) {
        if (service.quantidadeLutadores() < 2) {
            System.out.println("Cadastre pelo menos dois lutadores primeiro.");
            return;
        }

        exibirListaResumida(service);
        System.out.print("Número do desafiante: ");
        int idxDesafiante = sc.nextInt();
        System.out.print("Número do desafiado: ");
        int idxDesafiado = sc.nextInt();
        System.out.print("Quantidade de rounds: ");
        int numRounds = sc.nextInt();
        sc.nextLine();

        if (idxDesafiante < 1 || idxDesafiante > service.quantidadeLutadores()
                || idxDesafiado < 1 || idxDesafiado > service.quantidadeLutadores()) {
            System.out.println("Lutador inválido.");
        } else if (numRounds < 1) {
            System.out.println("A luta precisa ter pelo menos 1 round.");
        } else {
            service.realizarLutaMultiplayer(idxDesafiante - 1, idxDesafiado - 1, numRounds);
        }
    }

    private static void exibirListaResumida(UfcService service) {
        System.out.println("Escolha o(s) lutador(es):");
        for (int i = 0; i < service.quantidadeLutadores(); i++) {
            Lutador l = service.obterLutador(i);
            System.out.println((i + 1) + " - " + l.getNome()
                    + " (" + l.getCategoria() + ")"
                    + " | Cartel (V - D - E): " + l.getCartel());
        }
    }
}