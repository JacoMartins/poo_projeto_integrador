package com.poo.projetointegrador.model;

public class Livro extends ItemAcervo {
	private String autor;
	private String isbn;
	
	public Livro(String titulo, String autor, String isbn, int quantidade) {
		super(titulo, quantidade);
		setAutor(autor);
		setIsbn(isbn);
	}
	
	@Override
	public int prazoDias() {
		return 30;
	}

	// getters
		
	public String getAutor() {
		return autor;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setAutor(String autor) {
	    if (autor == null || autor.isBlank()) {
	        throw new IllegalArgumentException("Autor não pode ser vazio");
	    }
	    this.autor = autor;
	}
	
	public void setIsbn(String isbn) {
	    if (isbn == null || isbn.isBlank()) {
	        throw new IllegalArgumentException("Isbn não pode ser vazio");
	    }
	    this.isbn = isbn;
	}
	
	// tostring
	
	@Override
	public String toString() {
	    return "Livro " + super.toString() + " - " + autor + ", ISBN " + isbn;
	}
}
