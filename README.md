# 🥊 Simulador de Luta (UFC em Java)

Um sistema de simulação de combates desenvolvido em **Java**, estruturado com base nos princípios da Orientação a Objetos.

---

### 🚀 Sobre o Projeto

Este projeto simula um ambiente de gestão e combate de atletas de artes marciais mistas (MMA). A aplicação permite cadastrar lutadores, validar automaticamente as respetivas categorias de peso, consultar cartéis detalhados e executar combates dinâmicos, tanto de forma individual como em confronto direto com outros lutadores cadastrados.

---

### ✨ Funcionalidades Principais

* **Gestão de Atletas:**
  * Registo interativo de novos lutadores (nome, idade, nacionalidade, altura e peso).
  * Validação automática do peso e atribuição à categoria oficial correspondente (desde o Peso-Mosca até ao Peso-Pesado, com tratamento para atletas desclassificados).
  * Listagem formatada de todos os lutadores registados, exibindo o estado atual e cartéis (Vitórias - Derrotas - Empates).
* **Sistema de Combate:**
  * **Luta Individual:** O lutador selecionado faz a sua apresentação oficial e entra em combate com um resultado simulado aleatoriamente (vitória, derrota ou empate), atualizando o seu histórico de forma automática.
  * **Luta Multiplayer (1x1):** Permite desafiar outro lutador para um número customizado de rounds.
  * Validações de segurança para impedir combates contra o próprio lutador ou entre atletas de categorias de peso diferentes.

---

### 🛠️ Arquitetura e Tecnologias

O projeto está organizado em pacotes para garantir uma arquitetura limpa e organizada:
* **`aplicacao`**: Contém a classe principal (`UFC.java`) responsável pela interação com o utilizador através de menus em loop na consola.
* **`entidades`**: Contém as classes de domínio (`Lutador.java`, `LutaMultiplayer.java`) e o enumerador de regras de peso (`CategoriaPeso.java`).
* **`servicos`**: Contém a classe `UfcService.java`, que concentra a lógica de negócio e o armazenamento em memória utilizando listas (`ArrayList`).

---

### ⚙️ Como Executar o Projeto Localmente

1. **Clonar o repositório:**
   ```bash
   git clone https://github.com/gabrielAndrade01/simulador-luta.git
   
2. **Abrir na IDE:**
   Importe o projeto na sua IDE favorita compatível com Java (como *IntelliJ IDEA*, *Eclipse* ou *VS Code*).

3. **Executar a aplicação:**
   Localize a classe `UFC.java` dentro do pacote `aplicacao` e execute o método `main` para iniciar o programa no console.

---

### 👨‍💻 Autor

Desenvolvido por **Gabriel Andrade** — [LinkedIn](https://www.linkedin.com/in/gabrielandrdeli)   
