package arvore.binaria;

public class ArvoreLivros {//logica da arvore binaria de busca (ABB)
	
	private No raiz;
	
	public ArvoreLivros() {
		this.raiz = null;
	}
	
	//inserir
	
	public void inserir(Livro livro) {
		if(raiz == null) {
			raiz = new No(livro);
		} else {
			inserirRecursivo(raiz, livro);
		}
	}
	
	private void inserirRecursivo(No atual, Livro novoLivro) { //novoLivro, o que quer inserir
		//compara livro inteiro, mas usa o título para decidir
		if(novoLivro.compareTo(atual.livro) < 0) { //atual.livro o livro que está no nó atual
			if(atual.esquerda == null) {
				atual.esquerda = new No(novoLivro);
			} else {
				inserirRecursivo(atual.esquerda, novoLivro);
			}
		} else if (novoLivro.compareTo(atual.livro) > 0) { //compareTo compara os titulos
			if(atual.direita == null) {
				atual.direita = new No(novoLivro);
			} else {
				inserirRecursivo(atual.direita, novoLivro);
			}
		} else {
			System.out.println("Livro com título"+ novoLivro.getTitulo() +"já existe");
		}
	}
	
	//busca
	
	public Livro buscar(String titulo) {
		return buscaRecursivo(raiz, titulo);
	}
	
	private Livro buscaRecursivo(No atual, String titulo) {
		if(atual==null) {
			return null; //n encontrou
		}
		
		int comparacao = titulo.compareTo(atual.livro.getTitulo());

		if(comparacao < 0) {
			//titulo menor, esquerda
			return buscaRecursivo(atual.esquerda, titulo);
		} else if (comparacao > 0) {
			//direita, titulo maior
			return buscaRecursivo(atual.direita, titulo);
		}else {
			//encontra
			return atual.livro;
		}
	}
	
	//remocao
	public void remover(String titulo) {
		raiz = removerRecursivo(raiz, titulo);
	}
	
	private No removerRecursivo(No atual, String titulo) {
		if(atual == null) {
			System.out.println("Livro " + titulo +" não encontrado");
			return null;
		}
		
		int comparacao = titulo.compareTo(atual.livro.getTitulo());
		
		if(comparacao<0) {
			//procura esquerda
			atual.esquerda = removerRecursivo(atual.esquerda, titulo);
		}else if (comparacao > 0) {
			//procura direita
			atual.direita = removerRecursivo(atual.direita, titulo);
		}else {
			//encontrou: remover
			//nó folha, sem filhos
			if(atual.esquerda == null && atual.direita == null) {
				return null;
			}
			
			//nó com um filho
			if(atual.esquerda == null) {
				//só filho a direita
				return atual.direita;
			}
			if(atual.direita == null) {
				//só filho a esquerda
				return atual.esquerda;
			}
			
			//nó com dois filhos
			//encontra o menor nó da subárvore DIREITA (sucessor)
			No sucessor = encontraMenor(atual.direita);
			//copia os dados do sucessor para o nó atual
			atual.livro=sucessor.livro;
			
			//remove o sucessor da subárvore direita
			atual.direita = removerRecursivo(atual.direita, sucessor.livro.getTitulo());
		}
		
		return atual;
	}
	
	//metodo auxiliar para encontrar menor nó (mais a esquerda)
	private No encontraMenor(No atual) {
		while (atual.esquerda != null) {
			atual = atual.esquerda;
		}
		return atual;
	}
	
	//percurso
	//ordem alfabetica
	public void exibirEmOrdem() {
		System.out.println("=== Ordem Alfabética ===");
		exibirEmOrdemRecursivo(raiz);
		System.out.println();
	}
	
	private void exibirEmOrdemRecursivo(No atual) {
		if (atual != null) {
			exibirEmOrdemRecursivo(atual.esquerda);
			System.out.println(atual.livro);
			exibirEmOrdemRecursivo(atual.direita);
		}
	}
	 // préordem
    public void exibirPreOrdem() {
        System.out.println("\n=== PERCURSO PRÉ-ORDEM ===");
        exibirPreOrdemRecursivo(raiz);
        System.out.println();
    }
    
    private void exibirPreOrdemRecursivo(No atual) {
        if (atual != null) {
            System.out.println(atual.livro);
            exibirPreOrdemRecursivo(atual.esquerda);
            exibirPreOrdemRecursivo(atual.direita);
        }
    }
    
    // pósordem
    public void exibirPosOrdem() {
        System.out.println("\n=== PERCURSO PÓS-ORDEM ===");
        exibirPosOrdemRecursivo(raiz);
        System.out.println();
    }
    
    private void exibirPosOrdemRecursivo(No atual) {
        if (atual != null) {
            exibirPosOrdemRecursivo(atual.esquerda);
            exibirPosOrdemRecursivo(atual.direita);
            System.out.println(atual.livro);
        }
    }
}
