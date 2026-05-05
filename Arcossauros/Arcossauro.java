public class Arcossauro {
    protected String nome;

    public Arcossauro(String nome) {
        this.nome = nome;
    }

    public void exibirInfo() {
        System.out.println("Arcossauro: " + nome);
    }
}