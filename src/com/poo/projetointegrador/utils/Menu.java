package com.poo.projetointegrador.utils;

import java.util.ArrayList;
import java.util.List;

import com.poo.projetointegrador.model.DVD;
import com.poo.projetointegrador.model.ItemAcervo;
import com.poo.projetointegrador.model.Livro;
import com.poo.projetointegrador.model.Revista;
import com.poo.projetointegrador.model.TipoUsuario;
import com.poo.projetointegrador.model.Usuario;

public class Menu {
    public static int exibirMenuPrincipal(){
        System.out.println("------------------------------------");
        System.out.println("Sistema Biblioteca");
        System.out.println("1 - Alugar um item");
        System.out.println("2 - Devolver um item");
        System.out.println("3 - Cadastrar Item");
        System.out.println("4 - Cadastrar Usuário");
        System.out.println("5 - Opções");
        System.out.println("6 - Sair");
        System.out.println("------------------------------------");

        return Utilitarios.lerInteiro("Escolha: ", 1, 6);
    }

    public static int exibirMenuDeOpcoes(){
        System.out.println("------------------------------------");
        System.out.println("Opções");
        System.out.println("1 - Listar todos os usuários");
        System.out.println("2 - Listar todos os itens");
        System.out.println("3 - Listar itens emprestados");
        System.out.println("4 - Voltar ao menu anterior");
        System.out.println("------------------------------------");

        return Utilitarios.lerInteiro("Escolha: ", 1, 4);
    }

    // imprime qualquer lista usando o toString() de cada elemento
    public static void exibirLista(String titulo, List<?> lista, String mensagemVazia) {
        System.out.println("------------------------------------");
        System.out.println(titulo);
        System.out.println("------------------------------------");

        if (lista.isEmpty()) {
            System.out.println(mensagemVazia);
            return;
        }

        for (Object elemento : lista) {
            System.out.println(elemento);
        }
    }

    public static int exibirMenuDeItens(String operacao){
        System.out.println("------------------------------------");
        System.out.println("Sistema Biblioteca");
        System.out.printf("Selecione o tipo de item que você deseja %s\n", operacao);
        System.out.println("1 - Livro");
        System.out.println("2 - Revista");
        System.out.println("3 - DVD");
        System.out.println("4 - Voltar ao menu anterior");
        System.out.println("------------------------------------");

        return Utilitarios.lerInteiro("Escolha: ", 1, 4);
    }

    // mostra a lista e lê o id escolhido; devolve -1 para voltar ou quando a lista está vazia
    // (os ids começam em 0, por isso o "voltar" é -1)
    public static int escolherId(String titulo, List<?> lista, String mensagemVazia, String rotulo) {
        exibirLista(titulo, lista, mensagemVazia);

        if (lista.isEmpty()) {
            return -1;
        }

        return Utilitarios.lerInteiro(rotulo + " (-1 para voltar): ", -1, Integer.MAX_VALUE);
    }

    // pergunta o tipo, mostra só os itens daquele tipo e lê o id escolhido; devolve -1 para voltar
    public static int escolherItem(List<ItemAcervo> itens, String operacao) {
        int tipo = exibirMenuDeItens(operacao);

        if (tipo == 4) {
            return -1; // voltar ao menu anterior
        }

        List<ItemAcervo> filtrados = new ArrayList<ItemAcervo>();

        for (ItemAcervo item : itens) {
            if ((tipo == 1 && item instanceof Livro)
                    || (tipo == 2 && item instanceof Revista)
                    || (tipo == 3 && item instanceof DVD)) {
                filtrados.add(item);
            }
        }

        exibirLista("Itens disponíveis", filtrados, "Nenhum item desse tipo disponível.");

        if (filtrados.isEmpty()) {
            return -1;
        }

        // só aceita ids que aparecem na lista mostrada (ou -1 para voltar)
        while (true) {
            int id = Utilitarios.lerInteiro("ID do item (-1 para voltar): ", -1, Integer.MAX_VALUE);
            if (id == -1) {
                return -1;
            }
            for (ItemAcervo item : filtrados) {
                if (item.getId() == id) {
                    return id;
                }
            }
            System.out.println("Escolha um item da lista!");
        }
    }

    // lê os dados do console e monta o item; quem chama decide o que fazer com ele
    public static ItemAcervo lerNovoItem(String operacao) {
        int tipo = exibirMenuDeItens(operacao);

        if (tipo == 4) {
            return null; // voltar ao menu anterior
        }

        System.out.println("------------------------------------");

        try {
            String titulo = Utilitarios.lerTexto("Título: ");

            switch (tipo) {
                case 1:
                    //CASO: Livro
                    String autor = Utilitarios.lerTexto("Autor: ");
                    String isbn = Utilitarios.lerTexto("ISBN: ");
                    int quantidade_livro = Utilitarios.lerInteiroPositivo("Quantidade: ");
                    return new Livro(titulo, autor, isbn, quantidade_livro);
                case 2:
                    //CASO: Revista
                    int edicao = Utilitarios.lerInteiroPositivo("Edição: ");
                    int quantidade_revista = Utilitarios.lerInteiroPositivo("Quantidade: ");
                    return new Revista(titulo, edicao, quantidade_revista);
                case 3:
                    //CASO: DVD
                    int duracao = Utilitarios.lerInteiroPositivo("Duração (minutos): ");
                    int quantidade_dvd = Utilitarios.lerInteiroPositivo("Quantidade: ");
                    return new DVD(titulo, duracao, quantidade_dvd);
                default:
                    return null;
            }
        } catch (IllegalArgumentException e) {
            // validações dos setters das classes do modelo
            System.out.println("Erro ao cadastrar item: " + e.getMessage());
            return null;
        }
    }

    // lê os dados do console e monta o usuário; quem chama decide o que fazer com ele
    public static Usuario lerNovoUsuario() {
        System.out.println("------------------------------------");
        System.out.println("Tipo de Perfil");
        System.out.println("1 - Professor");
        System.out.println("2 - Aluno");
        System.out.println("3 - Voltar ao menu anterior");
        System.out.println("------------------------------------");

        int opcao = Utilitarios.lerInteiro("Escolha: ", 1, 3);

        if (opcao == 3) {
            return null; // voltar ao menu anterior
        }

        TipoUsuario perfil = opcao == 1 ? TipoUsuario.PROFESSOR : TipoUsuario.ALUNO;

        System.out.println("------------------------------------");

        try {
            String nome = Utilitarios.lerTexto("Escreva um nome de usuário: ");
            return new Usuario(nome, perfil);
        } catch (IllegalArgumentException e) {
            // validações dos setters do modelo (ex.: nome curto demais)
            System.out.println("Erro ao cadastrar usuário: " + e.getMessage());
            return null;
        }
    }
}
