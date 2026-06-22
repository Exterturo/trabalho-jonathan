package arvore.binaria;

public class No { //nos da arvore
	Livro livro;
	No esquerda;
	No direita;

	public No(Livro livro) {
		this.livro = livro;
		this.esquerda = null;
		this.direita = null;
	}
	
}

