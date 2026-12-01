package com.poo.projetointegrador.model;

public class Revista extends ItemAcervo {
	private int edicao;
	
	public Revista(String titulo, int edicao, int quantidade) {
		super(titulo, quantidade);
		setEdicao(edicao);
	}
	
	@Override
	public int prazoDias() {
		return 15;
	}
	
	// getters
	
	public int getEdicao() {
		return this.edicao;
	}
	
	// setters
	
	public void setEdicao(int edicao) {
	    if (edicao <= 0) {
	        throw new IllegalArgumentException("Edição não pode ser menor ou igual a 0.");
	    }
	    this.edicao = edicao;
	}
	
	// tostring
	
	@Override
	public String toString() {
	    return "Revista " + super.toString() + " - edição " + edicao;
	}
}
