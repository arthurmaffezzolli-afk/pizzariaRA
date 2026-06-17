public class PizzaSalgada extends Pizza {
    private String ingredienteEspecial;

    public PizzaSalgada(String nome, double preco, String ingredienteEspecial) {
        super(nome, preco);
        this.ingredienteEspecial = ingredienteEspecial;
    }

    public String getIngredienteEspecial() {
        return ingredienteEspecial;
    }

    public void setIngredienteEspecial(String ingredienteEspecial) {
        this.ingredienteEspecial = ingredienteEspecial;
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome() + " | Preço: R$ " + String.format("%.2f", getPreco()) + " | Ingrediente especial: " + getIngredienteEspecial());
    }
}
