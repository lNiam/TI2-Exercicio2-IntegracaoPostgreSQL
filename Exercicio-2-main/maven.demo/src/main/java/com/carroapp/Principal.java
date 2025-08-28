package com.carroapp;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        DAO dao = new DAO();
        dao.conectar();
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n MENU ");
            System.out.println("1 - Listar Tipos");
            System.out.println("2 - Inserir Tipo");
            System.out.println("3 - Atualizar Tipo");
            System.out.println("4 - Excluir Tipo");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("Lista de tipos:");
                    Tipo[] tipos = dao.getTipos();
                    if (tipos != null) {
                        for (Tipo t : tipos) {
                            System.out.println(t.toString());
                        }
                    } else {
                        System.out.println("Nenhum tipo cadastrado.");
                    }
                    break;

                case 2:
                    System.out.print("Digite a marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Digite o modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Digite o ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();
                    Tipo novoTipo = new Tipo(0, marca, modelo, ano);
                    if (dao.inserirTipo(novoTipo)) {
                        System.out.println("Tipo inserido com sucesso: " + novoTipo.toString());
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID do tipo a atualizar: ");
                    int idAtualizar = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Digite a nova marca: ");
                    String novaMarca = sc.nextLine();
                    System.out.print("Digite o novo modelo: ");
                    String novoModelo = sc.nextLine();
                    System.out.print("Digite o novo ano: ");
                    int novoAno = sc.nextInt();
                    sc.nextLine();
                    Tipo tipoAtualizado = new Tipo(idAtualizar, novaMarca, novoModelo, novoAno);
                    if (dao.atualizarTipo(tipoAtualizado)) {
                        System.out.println("Tipo atualizado com sucesso: " + tipoAtualizado.toString());
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID do tipo a excluir: ");
                    int idExcluir = sc.nextInt();
                    sc.nextLine();
                    if (dao.excluirTipo(idExcluir)) {
                        System.out.println("Tipo excluido com sucesso id: " + idExcluir);
                    }
                    break;

                case 5:
                    System.out.println("Saindo");
                    break;

                default:
                    System.out.println("Opçao invalida");
            }
        }

        dao.close();
        sc.close();
    }
}
