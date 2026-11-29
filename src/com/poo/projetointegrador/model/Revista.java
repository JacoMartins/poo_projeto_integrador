package com.poo.projetointegrador.model;

public class Revista extends ItemAcervo {
	private int edicao;
	
	public Revista(String titulo, int edicao) {
		super(titulo);
		this.edicao = edicao;
	}
	
	@Override
	public int prazoDias() {
		return 15;
	}
	
	// getters
	
	int getEdicao() {
		return this.edicao;
	}
	
	// setters
	
	public void setEdicao(int edicao) {
	    if (edicao == 0) {
	        throw new IllegalArgumentException("Edição não pode ser 0.");
	    }
	    this.edicao = edicao;
	}
}
