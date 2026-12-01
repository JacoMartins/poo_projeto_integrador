package com.poo.projetointegrador.model;

public class DVD extends ItemAcervo {
	private int duracaoMinutos;
	
	public DVD(String titulo, int duracaoMinutos, int quantidade) {
		super(titulo, quantidade);	
		setDuracaoMinutos(duracaoMinutos);
	}
	
	// metodo abstrato
	
	@Override
	public int prazoDias() {
		return 5;
	}
	
	// getters
	
	public int getDuracaoMinutos() {
		return this.duracaoMinutos;
	}
	
	// setters
	
	public void setDuracaoMinutos(int duracaoMinutos) {
		if (duracaoMinutos <= 0) throw new IllegalArgumentException("A duração em minutos do DVD tem que ser maior ou igual a 1.");
		this.duracaoMinutos = duracaoMinutos;
	}
	
	// tostring
	
	@Override
	public String toString() {
	    return "DVD " + super.toString() + " - " + duracaoMinutos + " min";
	}
}
