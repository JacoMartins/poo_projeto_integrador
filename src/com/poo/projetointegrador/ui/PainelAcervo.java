package com.poo.projetointegrador.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import com.poo.projetointegrador.model.Biblioteca;
import com.poo.projetointegrador.model.ItemAcervo;

// aba do acervo: lista os itens com filtros e cadastra novos itens
@SuppressWarnings("serial")
public class PainelAcervo extends JPanel {
	private static final String[] FILTRO_SITUACAO = { "Todos", "Disponíveis", "Indisponíveis" };

	private final Biblioteca biblioteca;
	private final Runnable aoAlterar;

	private final JComboBox<String> situacao = new JComboBox<String>(FILTRO_SITUACAO);
	private final JComboBox<String> tipo = new JComboBox<String>(UiUtils.FILTRO_TIPOS);
	private final Tabela<ItemAcervo> tabela;

	public PainelAcervo(Biblioteca biblioteca, Runnable aoAlterar) {
		super(new BorderLayout(0, 8));
		this.biblioteca = biblioteca;
		this.aoAlterar = aoAlterar;

		ModeloTabela<ItemAcervo> modelo = new ModeloTabela<ItemAcervo>()
				.coluna("ID", Integer.class, ItemAcervo::getId)
				.coluna("Tipo", String.class, UiUtils::tipoDoItem)
				.coluna("Título", String.class, ItemAcervo::getTitulo)
				.coluna("Detalhes", String.class, UiUtils::detalhesDoItem)
				.coluna("Prazo (dias)", Integer.class, ItemAcervo::prazoDias)
				.coluna("Disponíveis", Integer.class, ItemAcervo::getQuantidadeDisponivel)
				.coluna("Total", Integer.class, ItemAcervo::getQuantidadeTotal)
				.coluna("Situação", String.class, item -> item.disponivel() ? "Disponível" : "Indisponível");
		this.tabela = new Tabela<ItemAcervo>(modelo);
		this.tabela.destacarValores(7, "Indisponível");
		this.tabela.getColumnModel().getColumn(0).setMaxWidth(50);
		this.tabela.getColumnModel().getColumn(1).setMaxWidth(80);
		this.tabela.getColumnModel().getColumn(2).setPreferredWidth(200);
		this.tabela.getColumnModel().getColumn(3).setPreferredWidth(220);

		JButton cadastrar = new JButton("Cadastrar item...");
		cadastrar.addActionListener(e -> cadastrarItem());

		JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		filtros.add(new JLabel("Mostrar:"));
		filtros.add(this.situacao);
		filtros.add(new JLabel("Tipo:"));
		filtros.add(this.tipo);

		JPanel barra = new JPanel(new BorderLayout());
		barra.add(filtros, BorderLayout.WEST);
		barra.add(cadastrar, BorderLayout.EAST);

		this.situacao.addActionListener(e -> atualizar());
		this.tipo.addActionListener(e -> atualizar());

		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(barra, BorderLayout.NORTH);
		add(new JScrollPane(this.tabela), BorderLayout.CENTER);
	}

	public void atualizar() {
		List<ItemAcervo> base;
		switch (this.situacao.getSelectedIndex()) {
			case 1:
				base = this.biblioteca.listarItensDisponiveis();
				break;
			case 2:
				base = this.biblioteca.listarItensEmprestados();
				break;
			default:
				base = this.biblioteca.listarItens();
				break;
		}

		String tipoEscolhido = (String) this.tipo.getSelectedItem();
		List<ItemAcervo> filtrados = new ArrayList<ItemAcervo>();
		for (ItemAcervo item : base) {
			if (UiUtils.itemDoTipo(item, tipoEscolhido)) filtrados.add(item);
		}

		this.tabela.setLinhas(filtrados);
	}

	private void cadastrarItem() {
		ItemAcervo novo = DialogoItem.mostrar(SwingUtilities.getWindowAncestor(this));
		if (novo == null) return;

		this.biblioteca.criarItem(novo);
		this.aoAlterar.run();
		UiUtils.mostrarInfo(this, "Item cadastrado", "Item cadastrado com sucesso!\n" + novo);
	}
}
