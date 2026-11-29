package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public class ItemJaDisponivelException extends AppException {
	public ItemJaDisponivelException() {
		super("Item já disponível");
	}
	
	public ItemJaDisponivelException (String titulo) {
		super(String.format("Item %s já disponível.", titulo));
	}
}
