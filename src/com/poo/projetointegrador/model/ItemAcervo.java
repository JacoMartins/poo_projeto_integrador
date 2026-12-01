package com.poo.projetointegrador.model;

import com.poo.projetointegrador.exception.ItemIndisponivelException;
import com.poo.projetointegrador.exception.ItemJaDisponivelException;

public abstract class ItemAcervo {
	// estrutura dos dados
	private static int proximoId;
	
	private final int id;
	private String titulo;
	private int quantidade;
	private boolean disponivel;
	
	public ItemAcervo(String titulo, int quantidade) {
		this.id = ItemAcervo.proximoId++;
		setTitulo(titulo);
		setQuantidade(quantidade);
		setDisponivel(quantidade);
	}
	
	// getters
	
	public int getId() {
		return this.id;
	}
	
	public String getTitulo() {
		return this.titulo;
	}

	public int quantidade() {
		return this.quantidade;
	}
	
	public boolean disponivel() {
		return this.disponivel;
	}
	
	// setters
	
	public void setTitulo(String titulo) {
	    if (titulo == null || titulo.isBlank()) {
	        throw new IllegalArgumentException("Título não pode ser vazio");
	    }
	    this.titulo = titulo;
	}

	public void setQuantidade(int quantidade) {
		if (this.quantidade < 0) throw new IllegalArgumentException();
		this.quantidade = quantidade;
	}

	public void setDisponivel(int quantidade) {
		if (this.quantidade < 0) throw new IllegalArgumentException();
		if (this.quantidade == 0) this.disponivel = false;
		else this.disponivel = true;
	}
	
	// metodo abstrato
	public abstract int prazoDias();
	
	// metodos concretos // logica do emprestimo
	public void emprestar() throws ItemIndisponivelException {
		if (!this.disponivel) {
			throw new ItemIndisponivelException(this.titulo);
		}
		this.disponivel = false;
	}
	
	public void devolver() throws ItemJaDisponivelException {
		if (this.disponivel) {
			throw new ItemJaDisponivelException(this.titulo);
		}
		this.disponivel = true;
	}
	
	// tostring
	
	@Override
	public String toString() {
	    return String.format("#%d %s (%s)", id, titulo, this.disponivel ? "disponível" : "emprestado");
	}
}
