package entidades;

import java.util.Random;

public class LutaMultiplayer {
    private static final Random RANDOM = new Random();

    private Lutador desafiante;
    private Lutador desafiado;
    private Integer rounds;
    private Boolean aprovada;

    public LutaMultiplayer(Lutador desafiante, Lutador desafiado, Integer rounds) {
        this.desafiante = desafiante;
        this.desafiado = desafiado;
        this.rounds = rounds;
        this.aprovada = false;
    }

    public void marcarLuta() {
        if (desafiante.equals(desafiado)) {
            System.out.println("Luta reprovada: um lutador não pode lutar contra ele mesmo.");
            this.aprovada = false;
        } else if (desafiante.getCategoriaEnum() != desafiado.getCategoriaEnum()) {
            System.out.println("Luta reprovada: os lutadores são de categorias diferentes ("
                    + desafiante.getCategoria() + " x " + desafiado.getCategoria() + ").");
            this.aprovada = false;
        } else {
            System.out.println("Luta aprovada! Categoria: " + desafiante.getCategoria()
                    + " | " + rounds + " round(s).");
            this.aprovada = true;
        }
    }

    public void fight() {
        if (Boolean.FALSE.equals(aprovada)) {
            System.out.println("A luta não foi aprovada, então não pode acontecer.");
            return;
        }

        System.out.println("\n====== " + desafiante.getNome() + " x " + desafiado.getNome() + " ======");

        int roundsDesafiante = 0;
        int roundsDesafiado = 0;

        for (int i = 1; i <= rounds; i++) {
            if (RANDOM.nextBoolean()) {
                roundsDesafiante++;
                System.out.println("Round " + i + ": " + desafiante.getNome());
            } else {
                roundsDesafiado++;
                System.out.println("Round " + i + ": " + desafiado.getNome());
            }
        }

        System.out.println("\nPlacar final: " + desafiante.getNome() + " " + roundsDesafiante
                + " x " + roundsDesafiado + " " + desafiado.getNome());

        if (roundsDesafiante > roundsDesafiado) {
            System.out.println("🏆 Vencedor: " + desafiante.getNome() + "!");
            desafiante.ganharLuta();
            desafiado.perderLuta();
        } else if (roundsDesafiado > roundsDesafiante) {
            System.out.println("🏆 Vencedor: " + desafiado.getNome() + "!");
            desafiado.ganharLuta();
            desafiante.perderLuta();
        } else {
            System.out.println("🤝 A luta terminou em empate!");
            desafiante.empatarLuta();
            desafiado.empatarLuta();
        }
    }
}