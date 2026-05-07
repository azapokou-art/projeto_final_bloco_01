package ecommerce;

import java.util.Scanner;
import java.util.InputMismatchException;
import ecommerce.controller.ProdutoController;
import ecommerce.model.Livro;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	private static ProdutoController produtos = new ProdutoController();

	public static void main(String[] args) {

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

			try {
				opcao = leia.nextInt();
				leia.nextLine();

			} catch (InputMismatchException e) {
				opcao = -1;

				System.out.println("\nDigite um número inteiro!");
				leia.nextLine();

			}

			if (opcao == 0) {

				System.out.println("\nE-Commerce Livros - O seu universo literário!");
				sobre();
				leia.close();
				System.exit(0);

			}

			switch (opcao) {

			case 1:
				System.out.println("Cadastrar Livro\n\n");
				cadastrarProduto();
				break;

			case 2:
				System.out.println("Listar Livro\n\n");
				listarProdutos();
				break;

			case 3:
				System.out.println("Atualizar Livro\n\n");
				atualizarProduto();
				break;

			case 4:
				System.out.println("Deletar Livro\n\n");
				deletarProduto();
				break;

			default:
				System.out.println("\nOpção Inválida!\n");
				break;

			}
		}
	}
	
	private static void cadastrarProduto() {

		System.out.print("Digite o ID do Livro: ");
		long id = leia.nextLong();
		leia.nextLine();

		System.out.print("Digite o nome do Livro: ");
		String nome = leia.nextLine();

		System.out.print("Digite a categoria do Livro: ");
		String categoria = leia.nextLine();

		System.out.print("Digite o preço do Livro: ");
		float preco = leia.nextFloat();
		leia.nextLine();

		System.out.print("Digite o autor do Livro: ");
		String autor = leia.nextLine();

		produtos.cadastrar(
			new Livro(id, nome, categoria, preco, autor)
		);

	}
	
	private static void atualizarProduto() {

		System.out.print("Digite o ID do Livro: ");
		long id = leia.nextLong();
		leia.nextLine();

		System.out.print("Digite o nome do Livro: ");
		String nome = leia.nextLine();

		System.out.print("Digite a categoria do Livro: ");
		String categoria = leia.nextLine();

		System.out.print("Digite o preço do Livro: ");
		float preco = leia.nextFloat();
		leia.nextLine();

		System.out.print("Digite o autor do Livro: ");
		String autor = leia.nextLine();

		produtos.atualizar(
			new Livro(id, nome, categoria, preco, autor)
		);

	}
	
	private static void deletarProduto() {

		System.out.print("Digite o ID do Livro: ");
		long id = leia.nextLong();

		produtos.deletar(id);

	}
	
	private static void listarProdutos() {

		produtos.listarTodos();

	}

	public static void sobre() {

		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Aza Pokou");
		System.out.println("github.com/azapokou-art");
		System.out.println("*********************************************************");

	}
}
