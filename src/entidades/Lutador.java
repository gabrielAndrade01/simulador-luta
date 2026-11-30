package entidades;

import java.util.Random;

public class Lutador {
    private static final Random RANDOM = new Random();

    private String nome;
    private String nacionalidade;
    private Integer idade;
    private Float altura;
    private Float peso;
    private CategoriaPeso categoria;
    private Integer vitorias;
    private Integer derrotas;
    private Integer empates;

    public Lutador(String nome, String nacionalidade, Integer idade, Float altura, Float peso,
                   Integer vitorias, Integer derrotas, Integer empates) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
        this.categoria = CategoriaPeso.fromPeso(peso);
    }

    public void apresentar() {
        int proxVitoria = this.vitorias + 1;
        System.out.println("E vem aí, o lutador " + this.nome + ", ele é " + this.nacionalidade + 
                ", tem " + this.idade + " anos de idade, e veio para buscar a vitória número " + proxVitoria + " do seu cartel!!");
    }

    public String getCartel() {
        return vitorias + " - " + derrotas + " - " + empates;
    }

    public void lute() {
        int sorteio = RANDOM.nextInt(100);

        if (this.nome.equalsIgnoreCase("Gabriel Dimas") || sorteio < 80) {
            this.ganharLuta();
            System.out.println("🏆 " + this.nome + " venceu a luta!\n");
        } else if (sorteio < 97) {
            this.perderLuta();
            System.out.println("💥 " + this.nome + " perdeu a luta...\n");
        } else {
            this.empatarLuta();
            System.out.println("🤝 A luta terminou em empate!\n");
        }
    }

    public void status() {
        System.out.println("\n------ Status do Lutador ------");
        System.out.println("Nome: " + this.nome);
        System.out.println("Nacionalidade: " + this.nacionalidade);
        System.out.println("Idade: " + this.idade);
        System.out.println("Categoria: " + this.categoria.getDescricao());
        System.out.println("Altura: " + this.altura);
        System.out.println("Peso: " + this.peso);
        System.out.println("Cartel (V - D - E): " + this.getCartel());
        System.out.println("-----------------------------\n");
    }

    public void ganharLuta() { this.vitorias++; }
    public void perderLuta() { this.derrotas++; }
    public void empatarLuta() { this.empates++; }

    // Getters e Setters
    public String getNome() { return nome; }
    public String getNacionalidade() { return nacionalidade; }
    public Integer getIdade() { return idade; }
    public Float getAltura() { return altura; }
    public Float getPeso() { return peso; }
    public void setPeso(Float peso) {
        this.peso = peso;
        this.categoria = CategoriaPeso.fromPeso(peso);
    }
    public CategoriaPeso getCategoriaEnum() { return categoria; }
    public String getCategoria() { return categoria.getDescricao(); }
    public Integer getVitorias() { return vitorias; }
    public Integer getDerrotas() { return derrotas; }
    public Integer getEmpates() { return empates; }
}