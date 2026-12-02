package com.poo.projetointegrador.ui;

import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.JOptionPane;

import com.poo.projetointegrador.model.DVD;
import com.poo.projetointegrador.model.Emprestimo;
import com.poo.projetointegrador.model.ItemAcervo;
import com.poo.projetointegrador.model.Livro;
import com.poo.projetointegrador.model.Revista;
import com.poo.projetointegrador.model.TipoUsuario;

// funções de apresentação usadas pelas telas: textos, datas e mensagens
public final class UiUtils {
	public static final String[] TIPOS_ITEM = { "Livro", "Revista", "DVD" };
	public static final String[] FILTRO_TIPOS = { "Todos", "Livro", "Revista", "DVD" };

	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	// classe utilitária: não deve ser instanciada
	private UiUtils() {
	}

	public static String formatarData(LocalDate data) {
		return data == null ? "" : data.format(FORMATO_DATA);
	}

	public static String tipoDoItem(ItemAcervo item) {
		if (item instanceof Livro) return "Livro";
		if (item instanceof Revista) return "Revista";
		if (item instanceof DVD) return "DVD";
		return "Item";
	}

	// o que diferencia cada subtipo: autor e ISBN, edição ou duração
	public static String detalhesDoItem(ItemAcervo item) {
		if (item instanceof Livro livro) return livro.getAutor() + " · ISBN " + livro.getIsbn();
		if (item instanceof Revista revista) return "Edição " + revista.getEdicao();
		if (item instanceof DVD dvd) return dvd.getDuracaoMinutos() + " min";
		return "";
	}

	// "Todos" aceita qualquer item; os outros comparam com o tipo do item
	public static boolean itemDoTipo(ItemAcervo item, String tipo) {
		return tipo == null || tipo.equals("Todos") || tipo.equals(tipoDoItem(item));
	}

	public static String nomeDoPerfil(TipoUsuario perfil) {
		String nome = perfil.name().toLowerCase();
		return Character.toUpperCase(nome.charAt(0)) + nome.substring(1);
	}

	public static String situacaoDoEmprestimo(Emprestimo emprestimo) {
		if (!emprestimo.ativo()) return "Devolvido";
		if (emprestimo.getPrazoDevolucao().isBefore(LocalDate.now())) return "Atrasado";
		return "Ativo";
	}

	public static void mostrarErro(Component pai, String titulo, String mensagem) {
		JOptionPane.showMessageDialog(pai, mensagem, titulo, JOptionPane.ERROR_MESSAGE);
	}

	public static void mostrarAviso(Component pai, String titulo, String mensagem) {
		JOptionPane.showMessageDialog(pai, mensagem, titulo, JOptionPane.WARNING_MESSAGE);
	}

	public static void mostrarInfo(Component pai, String titulo, String mensagem) {
		JOptionPane.showMessageDialog(pai, mensagem, titulo, JOptionPane.INFORMATION_MESSAGE);
	}
}
