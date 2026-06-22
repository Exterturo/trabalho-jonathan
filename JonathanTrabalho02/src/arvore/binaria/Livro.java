package arvore.binaria;

public class Livro implements Comparable<Livro>{ //dados dos livros //recursivo?
	private String titulo;
	private String autor;
	private int ano;
	
	public Livro(String titulo, String autor, int ano) {
		this.titulo = titulo;
		this.autor = autor;
		this.ano = ano;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Título: " + titulo + " | Autor: " + autor + " | Ano: " + ano;
	}
	
	@Override
	public int compareTo(Livro outro) { //compareTo serve tanto para ordem numerico quanto alfabetico
		//retorna negativo se vier antes e positivo se vier depois
		return this.titulo.compareTo(outro.titulo);
	}
}
