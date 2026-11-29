package com.poo.projetointegrador.model;

public class Revista extends ItemAcervo {
	private int edicao;
	
	public Revista(String titulo, int edicao) {
		super(titulo);
		this.edicao = edicao;
	}
	
	public int prazoDias() {
		return 15;
	}
}
