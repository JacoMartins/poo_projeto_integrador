package com.poo.projetointegrador.model;

import com.poo.projetointegrador.exception.ItemIndisponivelException;
import com.poo.projetointegrador.exception.ItemJaDisponivelException;

// classe abstrata: não existe "um item qualquer", só Livro, Revista ou DVD
public abstract class ItemAcervo {
	// estrutura dos dados
	private static int proximoId;

	private final int id;
	private String titulo;
	private final int quantidadeTotal;   // quantas cópias a biblioteca possui (não muda)
	private int quantidadeDisponivel;    // quantas cópias estão na estante agora

	public ItemAcervo(String titulo, int quantidade) {
		// valida antes de gerar o id, para não "gastar" um id com um item inválido
		setTitulo(titulo);
		if (quantidade <= 0) {
			throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
		}

		this.id = ItemAcervo.proximoId++;
		this.quantidadeTotal = quantidade;
		this.quantidadeDisponivel = quantidade; // no cadastro, todas as cópias estão na estante
	}

	// getters

	public int getId() {
		return this.id;
	}

	public String getTitulo() {
		return this.titulo;
	}

	public int getQuantidadeTotal() {
		return this.quantidadeTotal;
	}

	public int getQuantidadeDisponivel() {
		return this.quantidadeDisponivel;
	}

	// a disponibilidade é calculada a partir da quantidade,
	// assim as duas informações nunca ficam diferentes uma da outra
	public boolean disponivel() {
		return this.quantidadeDisponivel > 0;
	}

	// setters
	// não há setter de quantidade: ela só muda pelos métodos emprestar() e devolver()

	public void setTitulo(String titulo) {
	    if (titulo == null || titulo.isBlank()) {
	        throw new IllegalArgumentException("Título não pode ser vazio");
	    }
	    this.titulo = titulo;
	}

	// metodo abstrato: cada subtipo define o próprio prazo
	public abstract int prazoDias();

	// metodos concretos // logica do emprestimo

	// tira uma cópia da estante; falha se não houver nenhuma
	public void emprestar() throws ItemIndisponivelException {
		if (!disponivel()) {
			throw new ItemIndisponivelException(this.titulo);
		}
		this.quantidadeDisponivel--;
	}

	// devolve uma cópia à estante; falha se todas as cópias já estiverem lá
	public void devolver() throws ItemJaDisponivelException {
		if (this.quantidadeDisponivel == this.quantidadeTotal) {
			throw new ItemJaDisponivelException(this.titulo);
		}
		this.quantidadeDisponivel++;
	}

	// tostring

	@Override
	public String toString() {
	    return String.format("#%d %s (%s, %d de %d)", id, titulo,
	    		disponivel() ? "disponível" : "indisponível", quantidadeDisponivel, quantidadeTotal);
	}
}
