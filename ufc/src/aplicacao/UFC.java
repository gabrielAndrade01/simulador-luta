package aplicacao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entidades.Lutador;
import entidades.LutaMultiplayer;

public class UFC {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		List<Lutador> lutadores = new ArrayList<>();

		String opcao = "";
		while (!opcao.equals("5")) {
			System.out.println();
			System.out.println("------Menu de opções------");
			System.out.println("1 - Cadastrar lutador");
			System.out.println("2 - Listar lutadores");
			System.out.println("3 - Lute");
			System.out.println("4 - Luta entre lutadores");
			System.out.println("5 - Sair");
			System.out.print("Opção: ");
			opcao = sc.nextLine();

			switch (opcao) {

			case "1": // CADASTRAR LUTADOR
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

				if (novo.getCategoria().equals("Desclassificado")) {
					System.out.println("Não é possível cadastrar um lutador com esse peso.");
				} else {
					lutadores.add(novo);
					System.out.println("Lutador cadastrado com sucesso!");
					novo.status();
				}
				break;

			case "2": // LISTAR LUTADORES
				if (lutadores.isEmpty()) {
					System.out.println("Nenhum lutador cadastrado ainda.");
				} else {
					for (int i = 0; i < lutadores.size(); i++) {
						System.out.println();
						System.out.println("Lutador nº " + (i + 1));
						lutadores.get(i).status();
					}
				}
				break;

			case "3": // LUTAR COM ALEATORY
				if (lutadores.isEmpty()) {
					System.out.println("Cadastre pelo menos um lutador primeiro.");
					break;
				}

				System.out.println("Escolha o lutador:");
				for (int i = 0; i < lutadores.size(); i++) {
					Lutador l = lutadores.get(i);
					System.out.println((i + 1) + " - " + l.getNome()
							+ " (" + l.getCategoria() + ")"
							+ " | Cartel (V - D - E): " + l.getCartel());
				}
				System.out.print("Número do lutador: ");
				int escolha = sc.nextInt();
				sc.nextLine();

				if (escolha < 1 || escolha > lutadores.size()) {
					System.out.println("Lutador inválido.");
				} else {
					Lutador escolhido = lutadores.get(escolha - 1);
					escolhido.apresentar();
					escolhido.lute();
					escolhido.status();
				}
				break;

			case "4": // LUTAS MULTIPLAYER
				if (lutadores.size() < 2) {
					System.out.println("Cadastre pelo menos dois lutadores primeiro.");
					break;
				}

				System.out.println("Escolha os lutadores:");
				for (int i = 0; i < lutadores.size(); i++) {
					Lutador l = lutadores.get(i);
					System.out.println((i + 1) + " - " + l.getNome()
							+ " (" + l.getCategoria() + ")"
							+ " | Cartel (V - D - E): " + l.getCartel());
				}

				System.out.print("Número do desafiante: ");
				int idxDesafiante = sc.nextInt();
				System.out.print("Número do desafiado: ");
				int idxDesafiado = sc.nextInt();
				System.out.print("Quantidade de rounds: ");
				int numRounds = sc.nextInt();
				sc.nextLine();

				if (idxDesafiante < 1 || idxDesafiante > lutadores.size()
						|| idxDesafiado < 1 || idxDesafiado > lutadores.size()) {
					System.out.println("Lutador inválido.");
				} else if (numRounds < 1) {
					System.out.println("A luta precisa ter pelo menos 1 round.");
				} else {
					LutaMultiplayer luta = new LutaMultiplayer(
							lutadores.get(idxDesafiante - 1), lutadores.get(idxDesafiado - 1), numRounds);
					luta.marcarLuta();
					luta.fight();
				}
				break;

			case "5": // SAIR
				System.out.println("Encerrando... até a próxima luta!");
				break;

			default:
				System.out.println("Opção inválida, tente novamente.");
			}
		}

		sc.close();
	}
}