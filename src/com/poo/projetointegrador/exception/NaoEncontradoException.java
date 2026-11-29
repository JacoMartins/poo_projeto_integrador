package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public class NaoEncontradoException extends AppException {
	public NaoEncontradoException() {
		super("Objeto não encontrado.");
	}
}
