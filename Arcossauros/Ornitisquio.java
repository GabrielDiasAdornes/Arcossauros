public class Ornitisquio extends Dinossauro {

    public Ornitisquio(String nome, String alimentacao) {
        super(nome, alimentacao);
    }

    @Override
    public void exibirInfo() {
        System.out.println("\nOrnitísquio:");
        super.exibirInfo();
    }
}