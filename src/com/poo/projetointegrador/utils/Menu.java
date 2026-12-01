package com.poo.projetointegrador.utils;

import java.util.Scanner;

public class Menu {
    private static Scanner sc = new Scanner(System.in);
    public static int exibirMenuPrincipal(){
        int opcao;
        do {
		    System.out.println("------------------------------------");
		    System.out.println("Sistema Biblioteca");
		    System.out.println("1 - Alugar um livro");
		    System.out.println("2 - Devolver um livro");
		    System.out.println("3 - Cadastrar Item");
		    System.out.println("4 - Cadastrar Usuário");
		    System.out.println("5 - Sair");
		    System.out.println("------------------------------------");

            System.out.print("Escolha: ");

            while (!sc.hasNextInt()) {
                System.out.println("Digite um número!");
                System.out.print("Escolha: ");
                sc.next();
            }

            opcao = sc.nextInt();

        } while (opcao < 1 || opcao > 5);
        return opcao;
    }

    public static int exibirMenuDeItens(String operacao){
        int opcao;
        do {
		    System.out.println("------------------------------------");
		    System.out.println("Sistema Biblioteca");
		    System.out.printf("Selecione o tipo de item que você deseja %s\n", operacao);
		    System.out.println("1 - Livro");
		    System.out.println("2 - Revista");
		    System.out.println("3 - DVD");
		    System.out.println("4 - Voltar ao menu anterior");
		    System.out.println("------------------------------------");

            System.out.print("Escolha: ");

            while (!sc.hasNextInt()) {
                System.out.println("Digite um número!");
                System.out.print("Escolha: ");
                sc.next();
            }

            opcao = sc.nextInt();

        } while (opcao < 1 || opcao > 4);
        return opcao;
    }
}
