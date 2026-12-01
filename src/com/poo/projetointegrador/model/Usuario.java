package com.poo.projetointegrador.model;

import java.time.LocalDate;

public class Usuario {
	// estrutura dos dados
	private static int proximoId;
	
	private final int id;
	private final String matricula;
	private String nome;
	private TipoUsuario perfil;
	// construtor
	public Usuario(String nome, TipoUsuario perfil) {
		this.id = Usuario.proximoId++;
		this.matricula = gerarMatricula();
		setNome(nome);
		setPerfil(perfil);
	}
	
	//metodo
	private String gerarMatricula() {
		LocalDate hoje = LocalDate.now();
	    int ano = hoje.getYear();
	    int semestre = hoje.getMonthValue() <= 6 ? 1 : 2;

	    return String.format("%d%d%04d", ano, semestre, this.id);
	}

	// geters
	public String getNome() {
		return this.nome;
	}
	
	public TipoUsuario getPerfil() {
		return this.perfil;
	}
	
	public int getId() {
		return this.id;
	}
	
	public String getMatricula() {
		return this.matricula;
	}

	//setters
	public void setNome(String nome) {
	    if (nome == null || nome.isBlank() || nome.length() <= 2) {
	        throw new IllegalArgumentException("Nome não pode ser vazio e deve ter mais de 2 caracteres.");
	    }
	    this.nome = nome;
	}

	public void setPerfil(TipoUsuario perfil) {
		if (perfil == null) throw new IllegalArgumentException("Não é permitido criar um usuário sem perfil.");
		this.perfil = perfil;
	}
	
	// tostring
	
	@Override
	public String toString() {
	    return String.format("#%d %s (%s) - matrícula %s", id, nome, perfil, matricula);
	}
}
