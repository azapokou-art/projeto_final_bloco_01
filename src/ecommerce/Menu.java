package ecommerce;

import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		int opcao;

		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                 E-COMMERCE LIVROS                  ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar Produto                    ");
			System.out.println("            2 - Listar Produtos                      ");
			System.out.println("            3 - Atualizar Produto                    ");
			System.out.println("            4 - Deletar Produto                      ");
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
				System.out.println("Cadastrar Produto\n\n");
				break;

			case 2:
				System.out.println("Listar Produtos\n\n");
				break;

			case 3:
				System.out.println("Atualizar Produto\n\n");
				break;

			case 4:
				System.out.println("Deletar Produto\n\n");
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
