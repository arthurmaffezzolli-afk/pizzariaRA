public class PizzaDoce extends Pizza {
    private String coberturaExtra;
    private String recheioDoce;

    public PizzaDoce(String nome, double preco, String coberturaExtra, String recheioDoce) {
        super(nome, preco);
        this.coberturaExtra = coberturaExtra;
        this.recheioDoce = recheioDoce;
    }

    public String getCoberturaExtra() {
        return coberturaExtra;
    }

    public void setCoberturaExtra(String coberturaExtra) {
        this.coberturaExtra = coberturaExtra;
    }

    public String getRecheioDoce() {
        return recheioDoce;
    }

    public void setRecheioDoce(String recheioDoce) {
        this.recheioDoce = recheioDoce;
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome() + " | Preço: R$ " + String.format("%.2f", getPreco()) + " | Cobertura: " + getCoberturaExtra() + " | Recheio doce: " + getRecheioDoce());
    }
}
