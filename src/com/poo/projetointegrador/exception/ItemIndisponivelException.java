package com.poo.projetointegrador.exception;

@SuppressWarnings("serial")
public class ItemIndisponivelException extends AppException {
	public ItemIndisponivelException () {
		super("Item indisponível.");
	}
}
