public class Masina1 {
    private String marca;
    private int anFabricatie;

    // Constructor personalizat cu doi parametri
    public Masina1(String marca, int anFabricatie) {
        System.out.println("Se construiește o mașină nouă...");
        this.marca = marca; // Atribuim valoarea parametrului câmpului clasei
        this.anFabricatie = anFabricatie;
    }

    public void afiseazaDetalii() {
        System.out.println("Marca: " + this.marca + ", An: " + this.anFabricatie);
    }
}
