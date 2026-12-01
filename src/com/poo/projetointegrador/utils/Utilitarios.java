package com.poo.projetointegrador.utils;

import java.util.Scanner;

public class Utilitarios {
	private static final Scanner sc = new Scanner(System.in);

	// classe utilitária: não deve ser instanciada
	private Utilitarios() {
	}

	// lê uma linha inteira (aceita espaços) e repete enquanto estiver vazia
	public static String lerTexto(String rotulo) {
		String valor;
		do {
			System.out.print(rotulo);
			valor = sc.nextLine().trim();
			if (valor.isEmpty()) {
				System.out.println("O campo não pode ficar vazio!");
			}
		} while (valor.isEmpty());
		return valor;
	}

	// lê um número inteiro entre min e max, repetindo até a entrada ser válida
	public static int lerInteiro(String rotulo, int min, int max) {
		while (true) {
			String entrada = lerTexto(rotulo);
			try {
				int valor = Integer.parseInt(entrada);
				if (valor >= min && valor <= max) {
					return valor;
				}
				if (max == Integer.MAX_VALUE) {
					System.out.printf("Digite um número maior ou igual a %d!%n", min);
				} else {
					System.out.printf("Digite um número entre %d e %d!%n", min, max);
				}
			} catch (NumberFormatException e) {
				System.out.println("Digite um número inteiro válido!");
			}
		}
	}

	// lê um número inteiro maior que zero
	public static int lerInteiroPositivo(String rotulo) {
		return lerInteiro(rotulo, 1, Integer.MAX_VALUE);
	}
}
