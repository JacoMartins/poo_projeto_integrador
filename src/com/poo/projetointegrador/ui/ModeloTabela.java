package com.poo.projetointegrador.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import javax.swing.table.AbstractTableModel;

// modelo de tabela genérico: cada coluna é um nome, um tipo e uma função que lê o valor do objeto
@SuppressWarnings("serial")
public class ModeloTabela<T> extends AbstractTableModel {
	private final List<String> nomes = new ArrayList<String>();
	private final List<Class<?>> classes = new ArrayList<Class<?>>();
	private final List<Function<T, ?>> valores = new ArrayList<Function<T, ?>>();
	private List<T> linhas = new ArrayList<T>();

	// adiciona uma coluna; devolve o próprio modelo para encadear as chamadas
	public ModeloTabela<T> coluna(String nome, Class<?> classe, Function<T, ?> valor) {
		this.nomes.add(nome);
		this.classes.add(classe);
		this.valores.add(valor);
		return this;
	}

	public void setLinhas(List<T> linhas) {
		this.linhas = new ArrayList<T>(linhas);
		fireTableDataChanged();
	}

	public T getLinha(int indice) {
		return this.linhas.get(indice);
	}

	@Override
	public int getRowCount() {
		return this.linhas.size();
	}

	@Override
	public int getColumnCount() {
		return this.nomes.size();
	}

	@Override
	public String getColumnName(int coluna) {
		return this.nomes.get(coluna);
	}

	@Override
	public Class<?> getColumnClass(int coluna) {
		return this.classes.get(coluna);
	}

	@Override
	public Object getValueAt(int linha, int coluna) {
		return this.valores.get(coluna).apply(this.linhas.get(linha));
	}
}
