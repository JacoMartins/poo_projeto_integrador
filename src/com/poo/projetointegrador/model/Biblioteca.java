package com.poo.projetointegrador.model;

import java.util.ArrayList;
import java.util.List;

import com.poo.projetointegrador.exception.EmprestimoJaDevolvidoException;
import com.poo.projetointegrador.exception.ItemIndisponivelException;
import com.poo.projetointegrador.exception.ItemJaDisponivelException;
import com.poo.projetointegrador.exception.LimiteDeEmprestimosException;
import com.poo.projetointegrador.exception.NaoEncontradoException;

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
		setNome(nome);
	}
	
	// getters
	public int getId() {
		return this.id;
	}

	public String getNome() {
		return this.nome;
	}

	// setters
	public void setNome(String nome) {
	    if (nome == null || nome.isBlank()) {
	        throw new IllegalArgumentException("Nome não pode ser vazio.");
	    }
	    this.nome = nome;
	}
	
	// criar
	
	public void criarItem(ItemAcervo item) {
		this.itens.add(item);
	}
	
	// registra um empréstimo e o devolve, para quem chamou poder mostrar o prazo
	public Emprestimo criarEmprestimo(Usuario usuario, ItemAcervo item) throws ItemIndisponivelException, LimiteDeEmprestimosException {
		int emprestimosAtivos = listarEmprestimosAtivosDoUsuario(usuario.getId()).size();

		// regra do perfil: o limite vem do enum TipoUsuario (ALUNO 3, PROFESSOR 10)
		if (emprestimosAtivos >= usuario.getPerfil().getLimite()) throw new LimiteDeEmprestimosException(usuario.getNome(), usuario.getPerfil().name());

		// emprestar() verifica a disponibilidade e só então tira uma cópia da estante;
		// se lançar a exceção, nada abaixo é executado e nenhum empréstimo é criado
		item.emprestar();

		Emprestimo emprestimo = new Emprestimo(usuario, item);
		this.emprestimos.add(emprestimo);
		return emprestimo;
	}
	
	public void criarUsuario(Usuario usuario) {
		this.usuarios.add(usuario);
	}
	
	// operaçoes
	
	// encerra um empréstimo ativo e o devolve, para quem chamou poder mostrar o que foi devolvido
	public Emprestimo devolverEmprestimo(int idEmprestimo) throws NaoEncontradoException, EmprestimoJaDevolvidoException, ItemJaDisponivelException {
		Emprestimo emprestimo = buscarEmprestimoAtivo(idEmprestimo);
		emprestimo.registrarDevolucao();
		return emprestimo;
	}
	
	// buscas
	
	public Emprestimo buscarEmprestimoAtivo(int idEmprestimo) throws NaoEncontradoException { 
		for (Emprestimo emprestimo : this.emprestimos) {
			if (emprestimo.getId() == idEmprestimo && emprestimo.ativo()) return emprestimo;
		}
		throw new NaoEncontradoException("Empréstimo ativo " + idEmprestimo + " não encontrado.");
	}
	
	public ItemAcervo buscarItem(int idItemAcervo) throws NaoEncontradoException { 
		for (ItemAcervo item : this.itens) {
			if (item.getId() == idItemAcervo) return item;
		}
		throw new NaoEncontradoException("Item do acervo " + idItemAcervo + " não encontrado.");
	}
	
	public Usuario buscarUsuario(int idUsuario) throws NaoEncontradoException { 
		for (Usuario usuario : this.usuarios) {
			if (usuario.getId() == idUsuario) return usuario;
		}
		throw new NaoEncontradoException("Usuário ID " + idUsuario + " não encontrado.");
	}
	
	// listagens
	
	public List<ItemAcervo> listarItens() {
		return List.copyOf(this.itens);
	}
	
	public List<ItemAcervo> listarItensDisponiveis() {
		List<ItemAcervo> resultado = new ArrayList<ItemAcervo>();
		
		for (ItemAcervo item : this.itens) {
			if (item.disponivel()) resultado.add(item);
		}
		
		return resultado;
	}
	
	public List<ItemAcervo> listarItensEmprestados() {
		List<ItemAcervo> resultado = new ArrayList<ItemAcervo>();
		
		for (ItemAcervo item : this.itens) {
			if (!item.disponivel()) resultado.add(item);
		}
		
		return resultado;
	}

	public List<Emprestimo> listarEmprestimos() {
		return List.copyOf(this.emprestimos);
	}
	
	public List<Emprestimo> listarEmprestimosAtivos() {
		List<Emprestimo> resultado = new ArrayList<Emprestimo>();

		for (Emprestimo emprestimo : this.emprestimos) {
		    if (emprestimo.ativo()) {
		        resultado.add(emprestimo);
		    }
		}
		
		return resultado;
	}
	
	public List<Emprestimo> listarEmprestimosAtivosDoUsuario(int idUsuario) {
		List<Emprestimo> resultado = new ArrayList<Emprestimo>();
		
		for (Emprestimo emprestimo : this.emprestimos) {
		    if (emprestimo.getUsuario().getId() == idUsuario && emprestimo.ativo()) {
		        resultado.add(emprestimo);
		    }
		}
		
		return resultado;
	}
	
	public List<Usuario> listarUsuarios() {
		return List.copyOf(this.usuarios);
	}
}
