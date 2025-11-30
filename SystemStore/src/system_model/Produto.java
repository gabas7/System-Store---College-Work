package system_model;

		public class Produto extends Item {
		private String marca; 
        public Produto(String nome, double preco, String marca) {
        super(nome, preco); 
        this.marca = marca;
    }


    public Produto() {}

    // getters e setters
    public String getMarca() { 
        return marca; 
    }

    public void setMarca(String marca) { 
        this.marca = marca; 
    }

    public String toString() {
        return "[PRODUTO] " + super.toString() + " | Marca: " + marca;
    }
}