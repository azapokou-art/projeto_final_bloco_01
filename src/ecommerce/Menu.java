package ecommerce;

import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		int opcao;

		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                 E-COMMERCE LIVROS                   ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar Livro                      ");
			System.out.println("            2 - Listar Livro                         ");
			System.out.println("            3 - Atualizar Livro                      ");
			System.out.println("            4 - Deletar Livro                        ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();

			if (opcao == 0) {

				System.out.println("\nE-Commerce Livros - O seu universo literário!");
				sobre();
				leia.close();
				System.exit(0);

			}

			switch (opcao) {

			case 1:
				System.out.println("Cadastrar Livro\n\n");
				break;

			case 2:
				System.out.println("Listar Livro\n\n");
				break;

			case 3:
				System.out.println("Atualizar Livro\n\n");
				break;

			case 4:
				System.out.println("Deletar Livro\n\n");
				break;

			default:
				System.out.println("\nOpção Inválida!\n");
				break;

			}
		}
	}

	public static void sobre() {

		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Aza Pokou");
		System.out.println("github.com/azapokou-art");
		System.out.println("*********************************************************");

	}
}
