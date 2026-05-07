package ecommerce.controller;

import java.util.ArrayList;

import ecommerce.model.Produto;
import ecommerce.repository.ProdutoRepository;

public class ProdutoController implements ProdutoRepository {

	private ArrayList<Produto> listaProdutos = new ArrayList<Produto>();

	@Override
	public void cadastrar(Produto produto) {

		listaProdutos.add(produto);
		System.out.println("\nO Produto foi cadastrado com sucesso!");

	}

	@Override
	public void listarTodos() {

		for (var produto : listaProdutos) {
			produto.visualizar();
		}

	}

	@Override
	public void atualizar(Produto produto) {

		System.out.println("\nProduto atualizado com sucesso!");

	}

	@Override
	public void deletar(long id) {

		System.out.println("\nProduto deletado com sucesso!");

	}

}
