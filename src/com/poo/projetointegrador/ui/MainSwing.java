package com.poo.projetointegrador.ui;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.poo.projetointegrador.model.Biblioteca;

// ponto de entrada da interface gráfica (o Main do pacote raiz continua sendo o menu de console)
public class MainSwing {
	public static void main(String[] args) {
		// usa a aparência do sistema operacional; se não der, fica a padrão do Swing
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			// mantém a aparência padrão
		}

		// o Swing deve ser criado e alterado só na thread de eventos
		SwingUtilities.invokeLater(() -> {
			Biblioteca biblioteca = new Biblioteca("Biblioteca");
			new JanelaPrincipal(biblioteca).setVisible(true);
		});
	}
}
