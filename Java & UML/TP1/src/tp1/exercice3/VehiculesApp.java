package tp1.exercice3;

public class VehiculesApp {
    public static void main(String[] args) {
        Vehicule[] vehicules = {
            new Voiture("Citadine", 180000, "Clio", 2024),
            new Moto("Roadster", 85000, "Yamaha", 700),
            new Avion("Avion commercial", 95000000, "Royal Air Maroc", 900)
        };

        for (Vehicule vehicule : vehicules) {
            vehicule.emettreSon();
            vehicule.afficherInformations();
        }
    }
}
