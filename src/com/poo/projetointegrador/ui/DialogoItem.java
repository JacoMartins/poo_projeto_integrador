package com.poo.projetointegrador.ui;

import java.awt.Window;
import java.text.ParseException;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import com.poo.projetointegrador.model.DVD;
import com.poo.projetointegrador.model.ItemAcervo;
import com.poo.projetointegrador.model.Livro;
import com.poo.projetointegrador.model.Revista;

// formulário de cadastro de item: os campos mudam conforme o tipo escolhido
@SuppressWarnings("serial")
public class DialogoItem extends DialogoBase {
	private final JComboBox<String> tipo = new JComboBox<String>(UiUtils.TIPOS_ITEM);
	private final JTextField titulo = new JTextField(24);
	private final JTextField autor = new JTextField(24);
	private final JTextField isbn = new JTextField(24);
	private final JSpinner edicao = criarSpinner();
	private final JSpinner duracao = criarSpinner();
	private final JSpinner quantidade = criarSpinner();

	// rótulos e campos de cada tipo, para mostrar só os do tipo escolhido
	private final JComponent[] camposLivro;
	private final JComponent[] camposRevista;
	private final JComponent[] camposDvd;

	private ItemAcervo itemCriado;

	private DialogoItem(Window dono) {
		super(dono, "Cadastrar item", "Cadastrar");

		adicionarCampo("Tipo:", this.tipo);
		adicionarCampo("Título:", this.titulo);
		JLabel rotuloAutor = adicionarCampo("Autor:", this.autor);
		JLabel rotuloIsbn = adicionarCampo("ISBN:", this.isbn);
		JLabel rotuloEdicao = adicionarCampo("Edição:", this.edicao);
		JLabel rotuloDuracao = adicionarCampo("Duração (min):", this.duracao);
		adicionarCampo("Quantidade:", this.quantidade);

		this.camposLivro = new JComponent[] { rotuloAutor, this.autor, rotuloIsbn, this.isbn };
		this.camposRevista = new JComponent[] { rotuloEdicao, this.edicao };
		this.camposDvd = new JComponent[] { rotuloDuracao, this.duracao };

		this.tipo.addActionListener(e -> mostrarCamposDoTipo());
		mostrarCamposDoTipo();
	}

	// abre o diálogo e devolve o item montado, ou null se o usuário cancelar
	public static ItemAcervo mostrar(Window dono) {
		DialogoItem dialogo = new DialogoItem(dono);
		return dialogo.exibir() ? dialogo.itemCriado : null;
	}

	private void mostrarCamposDoTipo() {
		String escolhido = (String) this.tipo.getSelectedItem();
		definirVisivel(this.camposLivro, "Livro".equals(escolhido));
		definirVisivel(this.camposRevista, "Revista".equals(escolhido));
		definirVisivel(this.camposDvd, "DVD".equals(escolhido));
		pack(); // ajusta o tamanho da janela aos campos visíveis
	}

	private static void definirVisivel(JComponent[] componentes, boolean visivel) {
		for (JComponent componente : componentes) {
			componente.setVisible(visivel);
		}
	}

	@Override
	protected boolean confirmar() {
		try {
			// aceita o número digitado mesmo que o usuário não tenha saído do campo
			this.edicao.commitEdit();
			this.duracao.commitEdit();
			this.quantidade.commitEdit();
		} catch (ParseException e) {
			UiUtils.mostrarAviso(this, "Dados inválidos", "Digite números inteiros válidos.");
			return false;
		}

		try {
			// os construtores e setters do modelo validam os dados
			String textoTitulo = this.titulo.getText().trim();
			int qtd = (Integer) this.quantidade.getValue();

			switch ((String) this.tipo.getSelectedItem()) {
				case "Livro":
					this.itemCriado = new Livro(textoTitulo, this.autor.getText().trim(), this.isbn.getText().trim(), qtd);
					break;
				case "Revista":
					this.itemCriado = new Revista(textoTitulo, (Integer) this.edicao.getValue(), qtd);
					break;
				default:
					this.itemCriado = new DVD(textoTitulo, (Integer) this.duracao.getValue(), qtd);
					break;
			}
			return true;
		} catch (IllegalArgumentException e) {
			UiUtils.mostrarAviso(this, "Dados inválidos", e.getMessage());
			return false;
		}
	}

	private static JSpinner criarSpinner() {
		return new JSpinner(new SpinnerNumberModel(1, 1, 100000, 1));
	}
}
