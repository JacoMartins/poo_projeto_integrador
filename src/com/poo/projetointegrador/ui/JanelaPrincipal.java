package com.poo.projetointegrador.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import com.poo.projetointegrador.model.Biblioteca;

// janela principal: cabeçalho com um resumo e uma aba para cada parte do sistema
@SuppressWarnings("serial")
public class JanelaPrincipal extends JFrame {
	private final Biblioteca biblioteca;

	private final PainelAcervo painelAcervo;
	private final PainelUsuarios painelUsuarios;
	private final PainelEmprestimos painelEmprestimos;
	private final JLabel resumo = new JLabel();

	public JanelaPrincipal(Biblioteca biblioteca) {
		super("Sistema " + biblioteca.getNome());
		this.biblioteca = biblioteca;

		// cada painel chama atualizar() depois de mudar algo,
		// assim as outras abas e o resumo também mostram os dados novos
		this.painelAcervo = new PainelAcervo(biblioteca, this::atualizar);
		this.painelUsuarios = new PainelUsuarios(biblioteca, this::atualizar);
		this.painelEmprestimos = new PainelEmprestimos(biblioteca, this::atualizar);

		JTabbedPane abas = new JTabbedPane();
		abas.addTab("Empréstimos", this.painelEmprestimos);
		abas.addTab("Acervo", this.painelAcervo);
		abas.addTab("Usuários", this.painelUsuarios);

		JLabel titulo = new JLabel("Sistema " + biblioteca.getNome());
		titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));

		JPanel cabecalho = new JPanel(new BorderLayout());
		cabecalho.setBorder(BorderFactory.createEmptyBorder(12, 14, 8, 14));
		cabecalho.add(titulo, BorderLayout.WEST);
		cabecalho.add(this.resumo, BorderLayout.EAST);

		setLayout(new BorderLayout());
		add(cabecalho, BorderLayout.NORTH);
		add(abas, BorderLayout.CENTER);

		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setMinimumSize(new Dimension(760, 480));
		setSize(1000, 620);
		setLocationRelativeTo(null);

		atualizar();
	}

	// recarrega todas as abas a partir da Biblioteca
	public void atualizar() {
		this.painelAcervo.atualizar();
		this.painelUsuarios.atualizar();
		this.painelEmprestimos.atualizar();

		this.resumo.setText(String.format("%d itens no acervo  ·  %d usuários  ·  %d empréstimos ativos",
				this.biblioteca.listarItens().size(),
				this.biblioteca.listarUsuarios().size(),
				this.biblioteca.listarEmprestimosAtivos().size()));
	}
}
