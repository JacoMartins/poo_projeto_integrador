package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public class LimiteDeEmprestimosException extends AppException {
	public LimiteDeEmprestimosException() {
		super("Limite de empréstimos atingido.");
	}
}
