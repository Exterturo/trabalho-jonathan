package arvore.binaria;

import java.util.Scanner;

public class Main { //menu interativo

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArvoreLivros biblioteca = new ArvoreLivros();
		
		popularArvore(biblioteca);
		
		while(true) {
			System.out.print("1 - Inserir Livro\n2 - Buscar livro por título\n3 - Remover livro\n4 - Exibir em-ordem\n5 - Exibir pré-ordem\n6 - Exibir pós-ordem\n0 - Sair");
			System.out.print("\nOpção: ");
			
			int opcao = scanner.nextInt(); 
			scanner.nextLine(); //limpar buffer
			
			if(opcao == 0) {
				System.out.println("Saindo do sistema");
				break;
			}
			
			try {
				switch (opcao) {
                case 1:
                    inserirLivro(scanner, biblioteca);
                    break;
                case 2:
                    buscarLivro(scanner, biblioteca);
                    break;
                case 3:
                    removerLivro(scanner, biblioteca);
                    break;
                case 4:
                    biblioteca.exibirEmOrdem();
                    break;
                case 5:
                    biblioteca.exibirPreOrdem();
                    break;
                case 6:
                    biblioteca.exibirPosOrdem();
                    break;
				
				}
			} catch (NumberFormatException e) { //n sei o que eu fiz, mas se remover essa linha começa a dar erro em tudo
				System.out.println("Entrada inválida! Digite uma opção válida");
			}	
		}
	}
	
	
	//metodo popular arvore
	private static void popularArvore(ArvoreLivros biblioteca) {
		biblioteca.inserir(new Livro("Dom Casmurro", "Machado de Assis", 1899));
		biblioteca.inserir(new Livro("O Alienista", "Machado de Assis", 1882));
		biblioteca.inserir(new Livro("A Moreninha", "Joaquim Manuel de Macedo", 1844));
		biblioteca.inserir(new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881));
		biblioteca.inserir(new Livro("O Pequeno Principe", "Saint-Exupéry", 1943));
		biblioteca.inserir(new Livro("1984", "George Orwell", 1949));
        biblioteca.inserir(new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954));
        biblioteca.inserir(new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 1997));
	}
	
	//inserir livro
	private static void inserirLivro(Scanner scanner, ArvoreLivros biblioteca) {
		System.out.print("Inserir novo livro");
		
		System.out.print("Título: ");
		String titulo = scanner.nextLine();
		
		System.out.print("Autor: ");
		String autor = scanner.nextLine();
		
		System.out.print("Ano de publicação: ");
		int ano = scanner.nextInt();
		scanner.nextLine();
		
		Livro novoLivro = new Livro(titulo, autor, ano);
		biblioteca.inserir(novoLivro);
		
		System.out.println("Livro " + titulo + " inserido");
	}
	
	//buscar livro
	private static void buscarLivro(Scanner scanner, ArvoreLivros biblioteca) {
		System.out.print("Buscar Livro");
		System.out.print("Digite o título do livro: ");
		String titulo = scanner.nextLine();
		Livro livroEncontrado = biblioteca.buscar(titulo);
		
		if(livroEncontrado != null) {
			System.out.println("Livro encontrado");
			System.out.println(livroEncontrado);
		} else {
			System.out.println("Livro " + livroEncontrado + " não encontrado");
		}
	}

	//remover livro
	private static void removerLivro(Scanner scanner, ArvoreLivros biblioteca) {
		System.out.println("Remover Livro");
		System.out.print("Digite o título do livro a ser removido: ");
		String titulo = scanner.nextLine();
		
		System.out.print("Deseja remover " + titulo + " (S/N): ");
		String confirmacao = scanner.nextLine();
		
		if(confirmacao.equalsIgnoreCase("S")) {
			biblioteca.remover(titulo);
			System.out.println("Livro removido");
		} else {
			System.out.println("Operação cancelada");
		}
	}
}
