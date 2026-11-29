package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public class LimiteDeEmprestimosException extends AppException {
	public LimiteDeEmprestimosException() {
		super("Limite de empréstimos atingido.");
	}
	
	public LimiteDeEmprestimosException(String usuario, String tipo) {
		super(String.format("Limite de empréstimos para %s do tipo %s atingido.", usuario, tipo));
	}
}
