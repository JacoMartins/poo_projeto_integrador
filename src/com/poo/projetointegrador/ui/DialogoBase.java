package com.poo.projetointegrador.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

// janela modal com um formulário (rótulo + campo por linha) e os botões confirmar/cancelar
@SuppressWarnings("serial")
public abstract class DialogoBase extends JDialog {
	private final JPanel formulario = new JPanel(new GridBagLayout());
	private int linha;
	private boolean confirmado;

	protected DialogoBase(Window dono, String titulo, String textoConfirmar) {
		super(dono, titulo, ModalityType.APPLICATION_MODAL);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		JButton botaoConfirmar = new JButton(textoConfirmar);
		JButton botaoCancelar = new JButton("Cancelar");

		// só fecha se confirmar() aceitar os dados; senão o usuário corrige e tenta de novo
		botaoConfirmar.addActionListener(e -> {
			if (confirmar()) {
				this.confirmado = true;
				dispose();
			}
		});
		botaoCancelar.addActionListener(e -> dispose());

		// Enter confirma e Esc cancela
		getRootPane().setDefaultButton(botaoConfirmar);
		getRootPane().registerKeyboardAction(e -> dispose(),
				KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);

		JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		botoes.add(botaoCancelar);
		botoes.add(botaoConfirmar);

		this.formulario.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
		setLayout(new BorderLayout());
		add(this.formulario, BorderLayout.CENTER);
		add(botoes, BorderLayout.SOUTH);
	}

	// adiciona uma linha "rótulo: campo" e devolve o rótulo, para quem chamou poder escondê-lo
	protected JLabel adicionarCampo(String rotulo, JComponent campo) {
		JLabel label = new JLabel(rotulo);
		label.setLabelFor(campo);

		GridBagConstraints c = new GridBagConstraints();
		c.gridy = this.linha;
		c.insets = new Insets(4, 4, 4, 4);
		c.anchor = GridBagConstraints.LINE_START;

		c.gridx = 0;
		this.formulario.add(label, c);

		c.gridx = 1;
		c.weightx = 1;
		c.fill = GridBagConstraints.HORIZONTAL;
		this.formulario.add(campo, c);

		this.linha++;
		return label;
	}

	// adiciona um componente ocupando a linha inteira (ex.: um texto de ajuda)
	protected void adicionarLinha(JComponent componente) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridy = this.linha++;
		c.gridx = 0;
		c.gridwidth = 2;
		c.insets = new Insets(8, 4, 4, 4);
		c.fill = GridBagConstraints.HORIZONTAL;
		this.formulario.add(componente, c);
	}

	// mostra o diálogo e espera ele fechar; devolve true se o usuário confirmou
	protected boolean exibir() {
		pack();
		setMinimumSize(getSize());
		setLocationRelativeTo(getOwner());
		setVisible(true); // bloqueia aqui até o diálogo ser fechado (modal)
		return this.confirmado;
	}

	// valida e executa a ação; devolve false para manter o diálogo aberto
	protected abstract boolean confirmar();
}
