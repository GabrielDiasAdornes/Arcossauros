public class Saurisquio extends Dinossauro {

    public Saurisquio(String nome, String alimentacao) {
        super(nome, alimentacao);
    }

    @Override
    public void exibirInfo() {
        System.out.println("\nSaurísquio:");
        super.exibirInfo();
    }
}