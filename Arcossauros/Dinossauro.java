public class Dinossauro extends Arcossauro {
    protected String alimentacao;

    public Dinossauro(String nome, String alimentacao) {
        super(nome);
        this.alimentacao = alimentacao;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Dinossauro: " + nome);
        System.out.println("Alimentação: " + alimentacao);
    }
}