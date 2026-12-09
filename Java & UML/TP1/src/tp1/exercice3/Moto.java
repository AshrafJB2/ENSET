package tp1.exercice3;

public class Moto extends Vehicule {
    private final String marque;
    private final int puissance;

    public Moto(String nom, double prix, String marque, int puissance) {
        super(nom, prix);
        this.marque = marque;
        this.puissance = puissance;
    }

    @Override
    public void emettreSon() {
        System.out.println("La moto rugit.");
    }

    @Override
    public void afficherInformations() {
        System.out.println("Moto{" + informationsBase() + ", marque='" + marque + "', puissance=" + puissance + "}");
    }
}
