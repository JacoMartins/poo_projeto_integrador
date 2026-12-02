package com.poo.projetointegrador.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.SwingUtilities;

import com.poo.projetointegrador.model.Biblioteca;
import com.poo.projetointegrador.model.Emprestimo;
import com.poo.projetointegrador.model.Usuario;

// aba de usuários: lista os usuários, cadastra novos e mostra os empréstimos ativos do selecionado
@SuppressWarnings("serial")
public class PainelUsuarios extends JPanel {
	private final Biblioteca biblioteca;
	private final Runnable aoAlterar;

	private final Tabela<Usuario> tabelaUsuarios;
	private final Tabela<Emprestimo> tabelaEmprestimos;
	private final JLabel tituloEmprestimos = new JLabel();
	private final JButton emprestar = new JButton("Novo empréstimo para este usuário...");

	public PainelUsuarios(Biblioteca biblioteca, Runnable aoAlterar) {
		super(new BorderLayout(0, 8));
		this.biblioteca = biblioteca;
		this.aoAlterar = aoAlterar;

		ModeloTabela<Usuario> modeloUsuarios = new ModeloTabela<Usuario>()
				.coluna("ID", Integer.class, Usuario::getId)
				.coluna("Nome", String.class, Usuario::getNome)
				.coluna("Perfil", String.class, u -> UiUtils.nomeDoPerfil(u.getPerfil()))
				.coluna("Matrícula", String.class, Usuario::getMatricula)
				.coluna("Empréstimos ativos", String.class, this::textoEmprestimosAtivos);
		this.tabelaUsuarios = new Tabela<Usuario>(modeloUsuarios);
		this.tabelaUsuarios.getColumnModel().getColumn(0).setMaxWidth(50);
		this.tabelaUsuarios.getColumnModel().getColumn(1).setPreferredWidth(220);
		this.tabelaUsuarios.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) atualizarEmprestimosDoUsuario();
		});

		ModeloTabela<Emprestimo> modeloEmprestimos = new ModeloTabela<Emprestimo>()
				.coluna("ID", Integer.class, Emprestimo::getId)
				.coluna("Tipo", String.class, emp -> UiUtils.tipoDoItem(emp.getItem()))
				.coluna("Item", String.class, emp -> emp.getItem().getTitulo())
				.coluna("Emprestado em", String.class, emp -> UiUtils.formatarData(emp.getDataEmprestimo()))
				.coluna("Devolver até", String.class, emp -> UiUtils.formatarData(emp.getPrazoDevolucao()))
				.coluna("Situação", String.class, UiUtils::situacaoDoEmprestimo);
		this.tabelaEmprestimos = new Tabela<Emprestimo>(modeloEmprestimos);
		this.tabelaEmprestimos.destacarValores(5, "Atrasado");
		this.tabelaEmprestimos.getColumnModel().getColumn(0).setMaxWidth(50);

		JButton cadastrar = new JButton("Cadastrar usuário...");
		cadastrar.addActionListener(e -> cadastrarUsuario());

		JPanel barra = new JPanel(new BorderLayout());
		barra.add(new JLabel("Selecione um usuário para ver os empréstimos ativos dele."), BorderLayout.WEST);
		barra.add(cadastrar, BorderLayout.EAST);

		this.emprestar.addActionListener(e -> emprestarParaSelecionado());

		JPanel cabecalhoEmprestimos = new JPanel(new BorderLayout());
		cabecalhoEmprestimos.add(this.tituloEmprestimos, BorderLayout.WEST);
		JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
		acoes.add(this.emprestar);
		cabecalhoEmprestimos.add(acoes, BorderLayout.EAST);

		JPanel painelEmprestimos = new JPanel(new BorderLayout(0, 6));
		painelEmprestimos.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
		painelEmprestimos.add(cabecalhoEmprestimos, BorderLayout.NORTH);
		painelEmprestimos.add(new JScrollPane(this.tabelaEmprestimos), BorderLayout.CENTER);

		JSplitPane divisao = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(this.tabelaUsuarios), painelEmprestimos);
		divisao.setResizeWeight(0.6);
		divisao.setBorder(null);

		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(barra, BorderLayout.NORTH);
		add(divisao, BorderLayout.CENTER);

		atualizarEmprestimosDoUsuario();
	}

	public void atualizar() {
		this.tabelaUsuarios.setLinhas(this.biblioteca.listarUsuarios());
		atualizarEmprestimosDoUsuario();
	}

	private String textoEmprestimosAtivos(Usuario usuario) {
		int ativos = this.biblioteca.listarEmprestimosAtivosDoUsuario(usuario.getId()).size();
		return ativos + " de " + usuario.getPerfil().getLimite();
	}

	private void atualizarEmprestimosDoUsuario() {
		Usuario selecionado = this.tabelaUsuarios.getSelecionado();

		if (selecionado == null) {
			this.tituloEmprestimos.setText("Empréstimos ativos: nenhum usuário selecionado");
			this.tabelaEmprestimos.setLinhas(List.of());
			this.emprestar.setEnabled(false);
			return;
		}

		this.tituloEmprestimos.setText("Empréstimos ativos de " + selecionado.getNome());
		this.tabelaEmprestimos.setLinhas(this.biblioteca.listarEmprestimosAtivosDoUsuario(selecionado.getId()));
		this.emprestar.setEnabled(true);
	}

	private void cadastrarUsuario() {
		Usuario novo = DialogoUsuario.mostrar(SwingUtilities.getWindowAncestor(this));
		if (novo == null) return;

		this.biblioteca.criarUsuario(novo);
		this.aoAlterar.run();
		UiUtils.mostrarInfo(this, "Usuário cadastrado", "Usuário cadastrado com sucesso!\n" + novo);
	}

	private void emprestarParaSelecionado() {
		Usuario selecionado = this.tabelaUsuarios.getSelecionado();
		if (selecionado == null) return;

		Emprestimo emprestimo = DialogoEmprestimo.mostrar(SwingUtilities.getWindowAncestor(this), this.biblioteca, selecionado);
		if (emprestimo == null) return;

		this.aoAlterar.run();
		UiUtils.mostrarInfo(this, "Empréstimo registrado", "Empréstimo registrado com sucesso!\n" + emprestimo);
	}
}
