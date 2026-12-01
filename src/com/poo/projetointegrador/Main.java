package com.poo.projetointegrador;

import java.util.Scanner;

import com.poo.projetointegrador.model.Biblioteca;
import com.poo.projetointegrador.model.ItemAcervo;
import com.poo.projetointegrador.model.Usuario;
import com.poo.projetointegrador.utils.Menu;

public class Main {
	public static void main(String[] args) {
		
		Biblioteca biblioteca = new Biblioteca("Biblioteca");

		int opcao,item;
		Usuario user;

        do {
            opcao = Menu.exibirMenuPrincipal();
            switch (opcao) {
				case 1:
                    System.out.println("Alugando item");
					item = Menu.exibirMenuDeItens("alugar");
                    break;
                case 2:
                    System.out.println("Devolvendo Item");
					item = Menu.exibirMenuDeItens("devolver");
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
