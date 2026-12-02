package com.poo.projetointegrador.model;

import java.time.LocalDate;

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
	
	public boolean ativo() {
		return this.ativo;
	}
	
	public LocalDate getPrazoDevolucao() {
		return prazoDevolucao;
	}
	
	public LocalDate getDataDevolucao() {
		return dataDevolucao;
	}
	
	// setters
	
	public void registrarDevolucao() {
		if (!ativo) throw new IllegalStateException("Empréstimo já devolvido!");
		
		item.devolver();
		this.dataDevolucao = LocalDate.now();
		this.ativo = false;
	}
	
	// tostring
	
	@Override
	public String toString() {
	    return String.format("#%d - %s - %s, devolver até %s", id, usuario.getNome(), item.getTitulo(), String.format("%s/%s/%s", prazoDevolucao.getDayOfMonth(), prazoDevolucao.getMonthValue(), prazoDevolucao.getYear()));
	}
}
