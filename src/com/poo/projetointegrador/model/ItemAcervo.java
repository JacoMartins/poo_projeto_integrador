package com.poo.projetointegrador.model;

import com.poo.projetointegrador.exception.ItemIndisponivelException;
import com.poo.projetointegrador.exception.ItemJaDisponivelException;

public abstract class ItemAcervo {
	// estrutura dos dados
	private static int proximoId;
	
	private final int id;
	private String titulo;
	private boolean disponivel;
	
	public ItemAcervo(String titulo) {
		this.id = proximoId++;
		this.titulo = titulo;
		this.disponivel = true;
	}
	
	// getters
	
	public int getId() {
		return this.id;
	}
	
	public String getTitulo() {
		return this.titulo;
	}
	
	public boolean getDisponivel() {
		return this.disponivel;
	}
	
	// setters
	
	public void setTitulo(String titulo) {
	    if (titulo == null || titulo.isBlank()) {
	        throw new IllegalArgumentException("Título não pode ser vazio");
	    }
	    this.titulo = titulo;
	}
	
	// metodo abstrato
	public abstract int prazoDias();
	
	// metodos concretos // logica do emprestimo
	public void emprestar() throws ItemIndisponivelException {
		if (!disponivel) {
			throw new ItemIndisponivelException();
		}
		disponivel = false;
	}
	
	public void devolver() throws ItemJaDisponivelException {
		if (disponivel) {
			throw new ItemJaDisponivelException();
		}
		disponivel = true;
	}
}
