package system_model;

    	public abstract class Item {
		protected int id; 
		protected String nome;
		protected double preco;

		public Item(String nome, double preco) {
			this.nome = nome;
			this.preco = preco;
	
	}

    public Item() {} 

// getters e setters 
 	public int getId() { return id; }
 	public void setId(int id) { this.id = id; }
 	public String getNome() { return nome; }
 	public void setNome(String nome) { this.nome = nome; }
 	public double getPreco() { return preco; }
 	public void setPreco(double preco) { this.preco = preco; }
 
 	public String toString() {
     return "ID: " + id + " | Nome: " + nome + " | Preço: R$ " + preco;
 	}

}