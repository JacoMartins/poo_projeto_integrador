package com.poo.projetointegrador.model;

import java.time.LocalDate;

import com.poo.projetointegrador.exception.EmprestimoJaDevolvidoException;
import com.poo.projetointegrador.exception.ItemJaDisponivelException;

// associa um Usuario a um ItemAcervo e guarda as datas do empréstimo
public class Emprestimo {
	// estrutura dos dados
	private static int proximoId;

	private final int id;
	private final Usuario usuario;
	private final ItemAcervo item;
	private final LocalDate dataEmprestimo;
	private final LocalDate prazoDevolucao;
	private LocalDate dataDevolucao;  // fica null enquanto o item não for devolvido
	private boolean ativo;

	//construtor
	public Emprestimo(Usuario usuario, ItemAcervo item) {
		this.id = proximoId++;
		this.usuario = usuario;
		this.item = item;
		this.dataEmprestimo = LocalDate.now();
		// polimorfismo: chama o prazoDias() de Livro, Revista ou DVD conforme o objeto real
	    this.prazoDevolucao = dataEmprestimo.plusDays(item.prazoDias());
		this.ativo = true;
	}

	//getters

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

	// operações

	// encerra o empréstimo e devolve a cópia à estante
	public void registrarDevolucao() throws EmprestimoJaDevolvidoException, ItemJaDisponivelException {
		if (!ativo) throw new EmprestimoJaDevolvidoException(this.id);

		// devolve o item primeiro: se falhar, o empréstimo continua ativo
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
