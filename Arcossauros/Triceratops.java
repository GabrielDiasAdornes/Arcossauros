public class Triceratops extends Ornitisquio {

    public Triceratops() {
        super("Triceratops", "Herbívoro");
    }

    @Override
    public void exibirInfo() {
        System.out.println("\n--- Triceratops ---");
        super.exibirInfo();
    }
}