package com.poo.projetointegrador.model;

import java.time.LocalDate;

import com.poo.projetointegrador.exception.ItemJaDisponivelException;

public class Emprestimo {
	// estrutura dos dado
	private static int proximoId;
	
	private final int id;
	private final Usuario usuario;
	private final ItemAcervo item;
	private final LocalDate dataEmprestimo;
	private LocalDate prazoDevolucao;
	private LocalDate dataDevolucao;
	private boolean ativo;
	
	//construtor
	public Emprestimo(Usuario usuario, ItemAcervo item) {
		this.id = proximoId++;
		this.usuario = usuario;
		this.item = item;
		this.dataEmprestimo = LocalDate.now();
	    this.prazoDevolucao = dataEmprestimo.plusDays(item.prazoDias());
		this.ativo = true;
	}

	//getters e setters
	
	public int getId() {
		return id;
	}
	
	public Usuario getUsuario() {
		return usuario;
	}

	public ItemAcervo getItem() {
		return item;
	}


	public LocalDate getDataEmprestimo() {
		return dataEmprestimo;
	}
	
	public boolean getAtivo() {
		return this.ativo;
	}
	
	public LocalDate getPrazoDevolucao() {
		return prazoDevolucao;
	}
	
	public LocalDate getDataDevolucao() {
		return dataDevolucao;
	}
	
	// setters
	
	public void registrarDevolucao() throws ItemJaDisponivelException {
		if (!ativo) throw new IllegalStateException("Item já devolvido!");
		
		this.dataDevolucao = LocalDate.now();
		this.ativo = false;
		item.devolver();
	}
}
