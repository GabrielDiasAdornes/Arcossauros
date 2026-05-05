public class Tiranossauro extends Saurisquio {

    public Tiranossauro() {
        super("Tiranossauro Rex", "Carnívoro");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n--- Tiranossauro Rex ---");
        super.exibirInfo();
    }
}