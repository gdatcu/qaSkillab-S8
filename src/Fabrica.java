public class Fabrica {
    public static void main(String[] args) {
        // Acum suntem obligați să furnizăm valorile la creare
        Masina1 masinaMea = new Masina1("Tesla", 2023);
        Masina1 masinaMea2 = new Masina1("Ford", 2025);
        masinaMea.afiseazaDetalii();
        masinaMea2.afiseazaDetalii();
    }
}