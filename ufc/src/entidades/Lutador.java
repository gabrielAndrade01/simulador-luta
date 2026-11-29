package entidades;

import java.util.Random;

public class Lutador {
	private String nome;
	private String nacionalidade;
	private Integer idade;
	private Float altura;
	private Float peso;
	private String categoria;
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
		definirCategoria();
	}
	
	public void apresentar() {
		int proxVitoria = this.getVitorias() + 1;
		System.out.println("E vem aí, o lutador " + this.getNome() + ", ele é " + this.getNacionalidade() + ", tem " + this.getIdade() +
				" anos de idade, e veio para buscar a vitoria número " + proxVitoria + " do seu cartel!!");
	}
	
	public String getCartel() {
		return vitorias + " - " + derrotas + " - " + empates;
	}
	
	private static final Random random = new Random();

	public void lute() {
		int sorteio = random.nextInt(100);

		
		if (this.getNome().equalsIgnoreCase("Gabriel Dimas")) {
			this.ganharLuta();
			System.out.println("🏆 " + this.getNome() + " venceu a luta!");
			System.out.println();
	    }else if (sorteio < 80) {  
			this.ganharLuta();
			System.out.println("🏆 " + this.getNome() + " venceu a luta!");
			System.out.println();
		} else if (sorteio < 97) {    
			this.perderLuta();
			System.out.println("💥 " + this.getNome() + " perdeu a luta...");
			System.out.println();
		} else {                     
			this.empatarLuta();
			System.out.println("🤝 A luta terminou em empate!");
			System.out.println();
		}
	}

	public void status() {
		System.out.println(" ");
		System.out.println("------Status do Lutador------" );
		System.out.println("Nome: " + this.getNome());
		System.out.println("Nacionalidade: " + this.getNacionalidade());
		System.out.println("Idade: " + this.getIdade());
		System.out.println("Categoria: " + this.getCategoria());
		System.out.println("Altura: " + this.getAltura());
		System.out.println("Peso: " + this.getPeso());
		System.out.println("Cartel (V - D - E): " + this.getCartel());
		System.out.println("-----------------------------");
		System.out.println(" ");
		
	}
	
	public void ganharLuta() {
		this.setVitorias(this.getVitorias() + 1); 
	}
	
	public void perderLuta() {
		this.setDerrotas(this.getDerrotas() + 1);
	}
	
	public void empatarLuta() {
		this.setEmpates(this.getEmpates() + 1);
	}
	
	public Float getPeso() {
		return peso;
	}

	public void setPeso(Float peso) {
		this.peso = peso;
		definirCategoria(); 
	}

	public String getCategoria() {
		return categoria;
	}

	private void definirCategoria() {
		if (peso < 51.00f || peso > 120.20f) {
			this.categoria = "Desclassificado";
		} else if (peso < 57.70f) {
			this.categoria = "Peso-Mosca";
		} else if (peso <= 62.20f) {
			this.categoria = "Peso-Galo";
		} else if (peso <= 65.80f) {
			this.categoria = "Peso-Pena";
		} else if (peso <= 70.30f) {
			this.categoria = "Peso-Leve";
		} else if (peso <= 77.10f) {
			this.categoria = "Peso Meio-Médio";
		} else if (peso <= 83.90f) {
			this.categoria = "Peso-Médio";
		} else if (peso <= 93.00f) {
			this.categoria = "Peso Meio-Pesado";
		} else {
			this.categoria = "Peso-Pesado";
		}
	}
	
	

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getNacionalidade() {
		return nacionalidade;
	}
	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}
	public Integer getIdade() {
		return idade;
	}
	public void setIdade(Integer idade) {
		this.idade = idade;
	}
	public Float getAltura() {
		return altura;
	}
	public void setAltura(Float altura) {
		this.altura = altura;
	}
	
	public Integer getVitorias() {
		return vitorias;
	}
	public void setVitorias(Integer vitorias) {
		this.vitorias = vitorias;
	}
	public Integer getDerrotas() {
		return derrotas;
	}
	public void setDerrotas(Integer derrotas) {
		this.derrotas = derrotas;
	}
	public Integer getEmpates() {
		return empates;
	}
	public void setEmpates(Integer empates) {
		this.empates = empates;
	}
	
	

}
