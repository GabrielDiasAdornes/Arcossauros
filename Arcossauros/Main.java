public class Main {
    public static void main(String[] args) {

        Arcossauro[] lista = {
                new Tecodonte(),
                new Pterossauro(),
                new Crocodilo(),
                new Tiranossauro(),
                new Triceratops()
        };

        for (Arcossauro a : lista) {
            a.exibirInfo();
        }
    }
}