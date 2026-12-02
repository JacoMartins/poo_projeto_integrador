package com.poo.projetointegrador.ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.Arrays;
import java.util.List;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;

// JTable que trabalha direto com os objetos do modelo (item, usuário, empréstimo)
@SuppressWarnings("serial")
public class Tabela<T> extends JTable {
	private static final Color COR_ALERTA = new Color(0xB3261E);

	private final ModeloTabela<T> modelo;

	public Tabela(ModeloTabela<T> modelo) {
		super(modelo);
		this.modelo = modelo;
		setAutoCreateRowSorter(true); // clicar no cabeçalho ordena a coluna
		setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		setFillsViewportHeight(true);
		setRowHeight(24);
		getTableHeader().setReorderingAllowed(false);
	}

	// objeto da linha selecionada, ou null se nada estiver selecionado
	public T getSelecionado() {
		int linhaVisivel = getSelectedRow();
		if (linhaVisivel < 0) return null;
		return this.modelo.getLinha(convertRowIndexToModel(linhaVisivel));
	}

	// troca as linhas mantendo selecionado o mesmo objeto, se ele ainda estiver na lista
	public void setLinhas(List<T> linhas) {
		T anterior = getSelecionado();
		this.modelo.setLinhas(linhas);

		if (anterior == null) return;
		for (int i = 0; i < this.modelo.getRowCount(); i++) {
			if (this.modelo.getLinha(i) == anterior) {
				int linhaVisivel = convertRowIndexToView(i);
				setRowSelectionInterval(linhaVisivel, linhaVisivel);
				return;
			}
		}
	}

	// mostra em vermelho e negrito os valores da coluna que pedem atenção (ex.: "Atrasado")
	public void destacarValores(int coluna, String... alertas) {
		List<String> listaAlertas = Arrays.asList(alertas);

		getColumnModel().getColumn(coluna).setCellRenderer(new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable tabela, Object valor, boolean selecionado,
					boolean foco, int linha, int col) {
				Component c = super.getTableCellRendererComponent(tabela, valor, selecionado, foco, linha, col);
				if (listaAlertas.contains(String.valueOf(valor))) {
					c.setFont(c.getFont().deriveFont(Font.BOLD));
					if (!selecionado) c.setForeground(COR_ALERTA);
				} else if (!selecionado) {
					c.setForeground(tabela.getForeground());
				}
				return c;
			}
		});
	}
}
