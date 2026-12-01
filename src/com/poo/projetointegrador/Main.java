package com.poo.projetointegrador;

import java.util.Scanner;

import com.poo.projetointegrador.model.Biblioteca;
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
                    System.out.println("Cadastrando Item");
					item = Menu.exibirMenuDeItens("cadastrar");
                    break;
                case 4:
					user = Usuario.cadastrarUsuario();
					biblioteca.criarUsuario(user);
                    break;
                case 5:
                    System.out.println("Encerrando...");
                    break;
            }

        } while (opcao != 5);
	}
}
