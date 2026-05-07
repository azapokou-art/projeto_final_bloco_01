package ecommerce.model;

public abstract class Produto {

	private long id;
	private String nome;
	private String categoria;
	private float preco;

	public Produto(long id, String nome, String categoria, float preco) {
		this.id = id;
		this.nome = nome;
		this.categoria = categoria;
		this.preco = preco;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public float getPreco() {
		return preco;
	}

	public void setPreco(float preco) {
		this.preco = preco;
	}

	public void visualizar() {

		System.out.println("*************************************");
		System.out.println("Dados do Produto");
		System.out.println("*************************************");
		System.out.println("ID do Produto: " + this.id);
		System.out.println("Nome do Produto: " + this.nome);
		System.out.println("Categoria: " + this.categoria);
		System.out.println("Preço: " + this.preco);

	}
}
