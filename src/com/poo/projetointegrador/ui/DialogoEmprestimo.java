package com.poo.projetointegrador.ui;

import java.awt.Window;
import java.time.LocalDate;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;

import com.poo.projetointegrador.exception.AppException;
import com.poo.projetointegrador.model.Biblioteca;
import com.poo.projetointegrador.model.Emprestimo;
import com.poo.projetointegrador.model.ItemAcervo;
import com.poo.projetointegrador.model.Usuario;

// novo empréstimo: escolhe o usuário, o tipo e um dos itens disponíveis daquele tipo
@SuppressWarnings("serial")
public class DialogoEmprestimo extends DialogoBase {
	private final Biblioteca biblioteca;

	private final JComboBox<Usuario> usuario;
	private final JComboBox<String> tipo = new JComboBox<String>(UiUtils.FILTRO_TIPOS);
	private final JComboBox<ItemAcervo> item = new JComboBox<ItemAcervo>();
	private final JLabel resumo = new JLabel(" ");

	private Emprestimo emprestimoCriado;

	private DialogoEmprestimo(Window dono, Biblioteca biblioteca, Usuario usuarioInicial) {
		super(dono, "Novo empréstimo", "Emprestar");
		this.biblioteca = biblioteca;

		this.usuario = new JComboBox<Usuario>(biblioteca.listarUsuarios().toArray(new Usuario[0]));
		if (usuarioInicial != null) this.usuario.setSelectedItem(usuarioInicial);

		adicionarCampo("Usuário:", this.usuario);
		adicionarCampo("Tipo:", this.tipo);
		adicionarCampo("Item:", this.item);
		adicionarLinha(this.resumo);

		this.usuario.addActionListener(e -> atualizarResumo());
		this.tipo.addActionListener(e -> carregarItens());
		this.item.addActionListener(e -> atualizarResumo());
		carregarItens();
	}

	// abre o diálogo e devolve o empréstimo registrado, ou null se o usuário cancelar
	public static Emprestimo mostrar(Window dono, Biblioteca biblioteca, Usuario usuarioInicial) {
		if (biblioteca.listarUsuarios().isEmpty()) {
			UiUtils.mostrarAviso(dono, "Novo empréstimo", "Nenhum usuário cadastrado.");
			return null;
		}
		if (biblioteca.listarItensDisponiveis().isEmpty()) {
			UiUtils.mostrarAviso(dono, "Novo empréstimo", "Nenhum item disponível para empréstimo.");
			return null;
		}

		DialogoEmprestimo dialogo = new DialogoEmprestimo(dono, biblioteca, usuarioInicial);
		return dialogo.exibir() ? dialogo.emprestimoCriado : null;
	}

	// mostra só os itens disponíveis do tipo escolhido
	private void carregarItens() {
		String tipoEscolhido = (String) this.tipo.getSelectedItem();
		DefaultComboBoxModel<ItemAcervo> modelo = new DefaultComboBoxModel<ItemAcervo>();

		for (ItemAcervo disponivel : this.biblioteca.listarItensDisponiveis()) {
			if (UiUtils.itemDoTipo(disponivel, tipoEscolhido)) modelo.addElement(disponivel);
		}

		this.item.setModel(modelo);
		atualizarResumo();
	}

	// prévia do empréstimo: prazo do item e quantos empréstimos o usuário já tem
	private void atualizarResumo() {
		Usuario escolhido = (Usuario) this.usuario.getSelectedItem();
		ItemAcervo itemEscolhido = (ItemAcervo) this.item.getSelectedItem();

		if (itemEscolhido == null) {
			this.resumo.setText("Nenhum item desse tipo disponível.");
			return;
		}

		int ativos = this.biblioteca.listarEmprestimosAtivosDoUsuario(escolhido.getId()).size();
		LocalDate prazo = LocalDate.now().plusDays(itemEscolhido.prazoDias());

		this.resumo.setText(String.format("<html>Devolver até <b>%s</b> (%d dias).<br>%s tem %d de %d empréstimos ativos.</html>",
				UiUtils.formatarData(prazo), itemEscolhido.prazoDias(), escolhido.getNome(), ativos,
				escolhido.getPerfil().getLimite()));
	}

	@Override
	protected boolean confirmar() {
		Usuario escolhido = (Usuario) this.usuario.getSelectedItem();
		ItemAcervo itemEscolhido = (ItemAcervo) this.item.getSelectedItem();

		if (itemEscolhido == null) {
			UiUtils.mostrarAviso(this, "Novo empréstimo", "Escolha um item da lista.");
			return false;
		}

		try {
			// a Biblioteca aplica as regras: limite do perfil e disponibilidade do item
			this.emprestimoCriado = this.biblioteca.criarEmprestimo(escolhido, itemEscolhido);
			return true;
		} catch (AppException e) {
			UiUtils.mostrarErro(this, "Erro ao alugar item", e.getMessage());
			return false;
		}
	}
}
