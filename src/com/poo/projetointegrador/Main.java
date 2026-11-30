package com.poo.projetointegrador;

import java.util.Scanner;

import com.poo.projetointegrador.model.Biblioteca;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		boolean primeiraExecucao = true;
		Biblioteca biblioteca;
		
		System.out.println("Sistema de biblioteca 1.0");
		
		if (primeiraExecucao) {
			System.out.println("Primeira execução? Insira o nome da biblioteca:");
			biblioteca = new Biblioteca(scanner.nextLine());
			System.out.printf("Biblioteca %s criada com sucesso.", biblioteca.getNome());
		}
	}
}
