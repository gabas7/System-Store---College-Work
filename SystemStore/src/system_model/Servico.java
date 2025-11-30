package system_model;

		public class Servico extends Item {
        private String tipoServico; 

        public Servico(String nome, double preco, String tipoServico) {
        super(nome, preco);
        this.tipoServico = tipoServico;
    }

    public Servico() {
    }

    public String getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(String tipoServico) {
        this.tipoServico = tipoServico;
    }
    
    public String toString() {
        return "[SERVIÇO] " + super.toString() + " | Tipo: " + tipoServico;
    }
}