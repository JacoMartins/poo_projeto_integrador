package com.poo.projetointegrador;

import com.poo.projetointegrador.exception.AppException;
import com.poo.projetointegrador.model.Biblioteca;
import com.poo.projetointegrador.model.Emprestimo;
import com.poo.projetointegrador.model.ItemAcervo;
import com.poo.projetointegrador.model.Usuario;
import com.poo.projetointegrador.utils.Menu;

public class Main {
	public static void main(String[] args) {
		
		Biblioteca biblioteca = new Biblioteca("Biblioteca");

		int opcao;
		Usuario user;

        do {
            opcao = Menu.exibirMenuPrincipal();
            switch (opcao) {
				case 1:
					try {
						int idUsuario = Menu.escolherId("Usuários", biblioteca.listarUsuarios(), "Nenhum usuário cadastrado.", "ID do usuário");
						if (idUsuario == -1) break;
						Usuario usuario = biblioteca.buscarUsuario(idUsuario);

						int idItem = Menu.escolherItem(biblioteca.listarItensDisponiveis(), "alugar");
						if (idItem == -1) break;
						ItemAcervo item = biblioteca.buscarItem(idItem);

						Emprestimo emprestimo = biblioteca.criarEmprestimo(usuario, item);
						System.out.println("------------------------------------");
						System.out.println("Empréstimo registrado com sucesso!");
						System.out.println(emprestimo); // mostra a data prevista de devolução
					} catch (AppException e) {
						// regras de negócio: item indisponível, limite atingido, id inexistente
						System.out.println("Erro ao alugar item: " + e.getMessage());
					}
                    break;
                case 2:
					try {
						int idEmprestimo = Menu.escolherId("Itens emprestados", biblioteca.listarEmprestimosAtivos(), "Nenhum item emprestado.", "ID do empréstimo");
						if (idEmprestimo == -1) break;

						Emprestimo devolvido = biblioteca.devolverEmprestimo(idEmprestimo);
						System.out.println("------------------------------------");
						System.out.println("Item devolvido com sucesso!");
						System.out.println(devolvido.getItem()); // mostra as cópias atualizadas
					} catch (AppException e) {
						// empréstimo inexistente, já devolvido ou todas as cópias já na estante
						System.out.println("Erro ao devolver item: " + e.getMessage());
					}
                    break;
                case 3:
					ItemAcervo novoItem = Menu.lerNovoItem("cadastrar");
					if (novoItem != null) {
						biblioteca.criarItem(novoItem);
						System.out.println("------------------------------------");
						System.out.println("Item cadastrado com sucesso!");
						System.out.println(novoItem);
					}
                    break;
                case 4:
					user = Menu.lerNovoUsuario();
					if (user != null) {
						biblioteca.criarUsuario(user);
						System.out.println("------------------------------------");
						System.out.println("Usuário cadastrado com sucesso!");
						System.out.println(user);
					}
                    break;
                case 5:
					int listagem;
					// repete o submenu até o usuário escolher "4 - Voltar"
					do {
						listagem = Menu.exibirMenuDeOpcoes();
						switch (listagem) {
							case 1:
								Menu.exibirLista("Usuários", biblioteca.listarUsuarios(), "Nenhum usuário cadastrado.");
								break;
							case 2:
								Menu.exibirLista("Acervo", biblioteca.listarItens(), "Nenhum item cadastrado.");
								break;
							case 3:
								Menu.exibirLista("Itens emprestados", biblioteca.listarEmprestimosAtivos(), "Nenhum item emprestado.");
								break;
						}
					} while (listagem != 4);
                    break;
                case 6:
                    System.out.println("Encerrando...");
                    break;
            }

        } while (opcao != 6);
	}
}
