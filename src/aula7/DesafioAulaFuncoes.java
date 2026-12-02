package aula7;

import java.util.Scanner;

public class DesafioAulaFuncoes {
    static String[] [] usuarios = new String[10][2] ;
    static int total = 0;
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar ");
            System.out.println("2 - Consultar ");
            System.out.println("3 - Atualizar ");
            System.out.println("4 - Deletar ");
            System.out.println("5 - Sair ");
            System.out.println("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                cadastrar();
            } else if (opcao == 2) {
                consultar();
            } else if (opcao == 3) {
                atualizar();
            } else if (opcao == 4) {
                deletar();
            }
        }
    }
    public static void cadastrar() {
        System.out.println("Nome: ");
        usuarios[total][0] = sc.nextLine();

        System.out.println("Email: ");
        usuarios[total][1] = sc.nextLine();

        total++;
        System.out.println("Cadastrado!: ");
    }

    public static void consultar(){
        System.out.println("\nID | NOME | EMAIL");
        for (int i = 0; i < total; i++) {
            System.out.println(i + " | " + usuarios[i][0] + " | " + usuarios[i][1]);
        }
    }
    public static void atualizar() {
        consultar();
        System.out.println("Digite o ID para atualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Novo nome: ");
        usuarios[id][0] = sc.nextLine();

        System.out.println("Novo e-mail: ");
        usuarios[id][1] = sc.nextLine();

        System.out.println("Atualizado!");
    }

    public static void deletar(){
        consultar();
        System.out.println("Digite o ID para deletar: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = id; i < total - 1; i++) {
            usuarios[i][0] = usuarios[i + 1][0];
            usuarios[i][1] = usuarios[i + 1][1];
        }
        total--;
        System.out.println("Deletado!");
    }

    }

