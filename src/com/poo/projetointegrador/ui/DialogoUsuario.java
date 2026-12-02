package com.poo.projetointegrador.ui;

import java.awt.Component;
import java.awt.Window;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JTextField;

import com.poo.projetointegrador.model.TipoUsuario;
import com.poo.projetointegrador.model.Usuario;

// formulário de cadastro de usuário: nome e perfil (a matrícula é gerada pelo modelo)
@SuppressWarnings("serial")
public class DialogoUsuario extends DialogoBase {
	private final JTextField nome = new JTextField(24);
	private final JComboBox<TipoUsuario> perfil = new JComboBox<TipoUsuario>(TipoUsuario.values());
	private final JLabel limite = new JLabel();

	private Usuario usuarioCriado;

	private DialogoUsuario(Window dono) {
		super(dono, "Cadastrar usuário", "Cadastrar");

		adicionarCampo("Nome:", this.nome);
		adicionarCampo("Perfil:", this.perfil);
		adicionarLinha(this.limite);

		// mostra "Aluno"/"Professor" em vez do nome da constante do enum
		this.perfil.setRenderer(new DefaultListCellRenderer() {
			@Override
			public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
					boolean selecionado, boolean foco) {
				Object texto = valor instanceof TipoUsuario tipo ? UiUtils.nomeDoPerfil(tipo) : valor;
				return super.getListCellRendererComponent(lista, texto, indice, selecionado, foco);
			}
		});
		this.perfil.addActionListener(e -> atualizarLimite());
		atualizarLimite();
	}

	// abre o diálogo e devolve o usuário montado, ou null se o usuário cancelar
	public static Usuario mostrar(Window dono) {
		DialogoUsuario dialogo = new DialogoUsuario(dono);
		return dialogo.exibir() ? dialogo.usuarioCriado : null;
	}

	private void atualizarLimite() {
		TipoUsuario escolhido = (TipoUsuario) this.perfil.getSelectedItem();
		this.limite.setText(String.format("%s pode ter até %d empréstimos ativos.",
				UiUtils.nomeDoPerfil(escolhido), escolhido.getLimite()));
	}

	@Override
	protected boolean confirmar() {
		try {
			// o construtor valida o nome e gera a matrícula
			this.usuarioCriado = new Usuario(this.nome.getText().trim(), (TipoUsuario) this.perfil.getSelectedItem());
			return true;
		} catch (IllegalArgumentException e) {
			UiUtils.mostrarAviso(this, "Dados inválidos", e.getMessage());
			return false;
		}
	}
}
