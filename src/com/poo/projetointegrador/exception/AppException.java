package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public abstract class AppException extends Exception {
	public AppException(String mensagem) {
		super(mensagem);
	}
}
