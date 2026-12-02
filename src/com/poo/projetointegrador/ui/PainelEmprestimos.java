package com.poo.projetointegrador.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import com.poo.projetointegrador.exception.AppException;
import com.poo.projetointegrador.model.Biblioteca;
import com.poo.projetointegrador.model.Emprestimo;

// aba de empréstimos: registra empréstimos e devoluções e mostra o histórico
@SuppressWarnings("serial")
public class PainelEmprestimos extends JPanel {
	private static final String[] FILTRO = { "Ativos", "Todos" };

	private final Biblioteca biblioteca;
	private final Runnable aoAlterar;

	private final JComboBox<String> filtro = new JComboBox<String>(FILTRO);
	private final Tabela<Emprestimo> tabela;
	private final JButton devolver = new JButton("Devolver selecionado");

	public PainelEmprestimos(Biblioteca biblioteca, Runnable aoAlterar) {
		super(new BorderLayout(0, 8));
		this.biblioteca = biblioteca;
		this.aoAlterar = aoAlterar;

		ModeloTabela<Emprestimo> modelo = new ModeloTabela<Emprestimo>()
				.coluna("ID", Integer.class, Emprestimo::getId)
				.coluna("Usuário", String.class, emp -> emp.getUsuario().getNome())
				.coluna("Tipo", String.class, emp -> UiUtils.tipoDoItem(emp.getItem()))
				.coluna("Item", String.class, emp -> emp.getItem().getTitulo())
				.coluna("Emprestado em", String.class, emp -> UiUtils.formatarData(emp.getDataEmprestimo()))
				.coluna("Devolver até", String.class, emp -> UiUtils.formatarData(emp.getPrazoDevolucao()))
				.coluna("Devolvido em", String.class, emp -> UiUtils.formatarData(emp.getDataDevolucao()))
				.coluna("Situação", String.class, UiUtils::situacaoDoEmprestimo);
		this.tabela = new Tabela<Emprestimo>(modelo);
		this.tabela.destacarValores(7, "Atrasado");
		this.tabela.getColumnModel().getColumn(0).setMaxWidth(50);
		this.tabela.getColumnModel().getColumn(2).setMaxWidth(80);
		this.tabela.getColumnModel().getColumn(3).setPreferredWidth(200);

		// o botão de devolver só fica ativo com um empréstimo ativo selecionado
		this.tabela.getSelectionModel().addListSelectionListener(e -> atualizarBotoes());

		// clique duplo num empréstimo ativo também devolve
		this.tabela.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2 && devolver.isEnabled()) devolverSelecionado();
			}
		});

		JButton novo = new JButton("Novo empréstimo...");
		novo.addActionListener(e -> novoEmprestimo());
		this.devolver.addActionListener(e -> devolverSelecionado());
		this.filtro.addActionListener(e -> atualizar());

		JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		filtros.add(new JLabel("Mostrar:"));
		filtros.add(this.filtro);

		JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
		acoes.add(this.devolver);
		acoes.add(novo);

		JPanel barra = new JPanel(new BorderLayout());
		barra.add(filtros, BorderLayout.WEST);
		barra.add(acoes, BorderLayout.EAST);

		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(barra, BorderLayout.NORTH);
		add(new JScrollPane(this.tabela), BorderLayout.CENTER);

		atualizarBotoes();
	}

	public void atualizar() {
		boolean somenteAtivos = this.filtro.getSelectedIndex() == 0;
		this.tabela.setLinhas(somenteAtivos ? this.biblioteca.listarEmprestimosAtivos() : this.biblioteca.listarEmprestimos());
		atualizarBotoes();
	}

	private void atualizarBotoes() {
		Emprestimo selecionado = this.tabela.getSelecionado();
		this.devolver.setEnabled(selecionado != null && selecionado.ativo());
	}

	private void novoEmprestimo() {
		Emprestimo emprestimo = DialogoEmprestimo.mostrar(SwingUtilities.getWindowAncestor(this), this.biblioteca, null);
		if (emprestimo == null) return;

		this.aoAlterar.run();
		UiUtils.mostrarInfo(this, "Empréstimo registrado", "Empréstimo registrado com sucesso!\n" + emprestimo);
	}

	private void devolverSelecionado() {
		Emprestimo selecionado = this.tabela.getSelecionado();
		if (selecionado == null) return;

		int resposta = JOptionPane.showConfirmDialog(this,
				String.format("Devolver \"%s\" emprestado para %s?", selecionado.getItem().getTitulo(), selecionado.getUsuario().getNome()),
				"Devolver item", JOptionPane.YES_NO_OPTION);
		if (resposta != JOptionPane.YES_OPTION) return;

		try {
			Emprestimo devolvido = this.biblioteca.devolverEmprestimo(selecionado.getId());
			this.aoAlterar.run();
			UiUtils.mostrarInfo(this, "Item devolvido", "Item devolvido com sucesso!\n" + devolvido.getItem());
		} catch (AppException e) {
			// empréstimo inexistente, já devolvido ou todas as cópias já na estante
			UiUtils.mostrarErro(this, "Erro ao devolver item", e.getMessage());
		}
	}
}
