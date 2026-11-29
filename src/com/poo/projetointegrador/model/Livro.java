package com.poo.projetointegrador.model;

public class Livro extends ItemAcervo {
	private String autor;
	private String isbn;
	
	public Livro(String titulo, String autor, String isbn) {
		super(titulo);
		this.autor = autor;
		this.isbn = isbn;
	}
	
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
}
