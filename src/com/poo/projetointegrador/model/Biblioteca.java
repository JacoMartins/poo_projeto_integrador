package com.poo.projetointegrador.model;

import java.util.ArrayList;
import java.util.List;

import com.poo.projetointegrador.exception.ItemIndisponivelException;
import com.poo.projetointegrador.exception.LimiteDeEmprestimosException;

public class Biblioteca {
	// estrutura dos dados
	private static int proximoId;
	
	private final int id;
	private String nome;
	private List<ItemAcervo> itens = new ArrayList<ItemAcervo>();
	private List<Emprestimo> emprestimos = new ArrayList<Emprestimo>();
	private List<Usuario> usuarios = new ArrayList<Usuario>();
	
	// construtor
	public Biblioteca(String nome) {
		this.id = proximoId++;
		this.nome = nome;
	}
	
	// getters
	public int getId() {
		return this.id;
	}

	public String getNome() {
		return this.nome;
	}

	public List<ItemAcervo> getItens() {
		return this.itens;
	}

	public List<Emprestimo> getEmprestimos() {
		return this.emprestimos;
	}
	
	public List<Usuario> getUsuarios() {
		return this.usuarios;
	}
	
	// setters
	public void setNome(String nome) {
	    if (nome == null || nome.isBlank()) {
	        throw new IllegalArgumentException("Nome não pode ser vazio.");
	    }
	    this.nome = nome;
	}
	
	// metodos
	
	public void criarItem(ItemAcervo item) {
		itens.add(item);
	}
	
	public void criarEmprestimo(Usuario usuario, ItemAcervo item) throws ItemIndisponivelException, LimiteDeEmprestimosException {
		int emprestimosAtivos = emprestimosDoUsuario(usuario.getId()).size();
		
		if (emprestimosAtivos >= usuario.getPerfil().getLimite()) throw new LimiteDeEmprestimosException();
		item.emprestar();
		
		Emprestimo emprestimo = new Emprestimo(usuario, item);
		emprestimos.add(emprestimo);
	}
	
	public List<Emprestimo> emprestimosDoUsuario(int idUsuario) {
		List<Emprestimo> resultado = new ArrayList<>();
		
		for (Emprestimo emprestimo : emprestimos) {
		    if (emprestimo.getUsuario().getId() == idUsuario && emprestimo.getAtivo()) {
		        resultado.add(emprestimo);
		    }
		}
		
		return resultado;
	}
	
	public void criarUsuario(Usuario usuario) {
		usuarios.add(usuario);
	}
}
