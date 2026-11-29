package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public class NaoEncontradoException extends AppException {
	public NaoEncontradoException(String titulo) {
		super(titulo.isBlank() ? titulo : "Objeto não encontrado.");
	}
}
