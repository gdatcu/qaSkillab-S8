
public class Masina {
    // Câmpuri
    public String marca;
    public String model;
    public double vitezaCurenta;


    // Metodă care modifică starea (vitezaCurenta)
    // Nu returnează nimic (void) și primește un parametru.

    public void accelereaza(double crestereViteza) {
        this.vitezaCurenta += crestereViteza; // this.vitezaCurenta = this.vitezaCurenta + crestereViteza
        System.out.println("Mașina accelerează la " + this.vitezaCurenta + " km/h.");
        System.out.println("Acum viteza curenta este de: " + this.vitezaCurenta + " Km/h.");
    }

    // Metodă care returnează o valoare (String) și nu are parametri.
    public String getDescriere() {
        return "Masina: " + this.marca + " " + this.model;
    }

    // Metodă care nu returnează nimic și nu are parametri.
    public void claxoneaza() {
        System.out.println("Beep! Beep!");
    }

    public static void main(String[] args) {
        Masina masina1 = new Masina();
        masina1.marca = "Dacia";
        masina1.model = "Duster";
        masina1.vitezaCurenta = 25.0;

        masina1.accelereaza(25);

        String masina1Desc = masina1.getDescriere();
        System.out.println(masina1Desc);

        masina1.claxoneaza();


    }
}

