package com.poo.projetointegrador.model;

import java.time.LocalDate;

public class Emprestimo {
	// estrutura dos dado
	private static int proximoId;
	
	private final int id;
	private final Usuario usuario;
	private final ItemAcervo item;
	private LocalDate dataEmprestimo;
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

	public void setDataEmprestimo(LocalDate dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}

	public void setPrazoDevolucao(LocalDate prazoDevolucao) {
		this.prazoDevolucao = prazoDevolucao;
	}

	public void setDataDevolucao(LocalDate dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
		this.ativo = false;
	}
}
