package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public class ItemIndisponivelException extends AppException {
	public ItemIndisponivelException () {
		super("Item indisponível.");
	}
	
	public ItemIndisponivelException (String titulo) {
		super(String.format("Item %s indisponível.", titulo));
	}
}
