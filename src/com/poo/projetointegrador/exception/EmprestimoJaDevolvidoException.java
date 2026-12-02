package com.poo.projetointegrador.exception;

// lançada quando se tenta devolver um empréstimo que já foi encerrado
@SuppressWarnings("serial")
public class EmprestimoJaDevolvidoException extends AppException {
	public EmprestimoJaDevolvidoException() {
		super("Empréstimo já devolvido.");
	}

	public EmprestimoJaDevolvidoException(int idEmprestimo) {
		super(String.format("Empréstimo #%d já foi devolvido.", idEmprestimo));
	}
}
