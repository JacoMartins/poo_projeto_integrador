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
	
	// metodo abstrato
	public abstract int prazoDias();
	
	// logica do emprestimo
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
