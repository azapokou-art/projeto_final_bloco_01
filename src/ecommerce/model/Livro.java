package ecommerce.model;

public class Livro extends Produto {

	private String autor;

	public Livro(long id, String nome, String categoria, float preco, String autor) {
		super(id, nome, categoria, preco);
		this.autor = autor;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Autor: " + this.autor);
	}

}
