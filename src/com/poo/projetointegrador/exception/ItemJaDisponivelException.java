package com.poo.projetointegrador.exception;

// lançada quando se tenta devolver uma cópia de um item que já está com todas as cópias na estante
@SuppressWarnings("serial")
public class ItemJaDisponivelException extends AppException {
	public ItemJaDisponivelException() {
		super("Todas as cópias do item já estão disponíveis.");
	}

	public ItemJaDisponivelException(String titulo) {
		super(String.format("Todas as cópias de %s já estão disponíveis.", titulo));
	}
}
