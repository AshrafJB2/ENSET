package tp1.exercice3;

public class Avion extends Vehicule {
    private final String compagnie;
    private final double vitesseMax;

    public Avion(String nom, double prix, String compagnie, double vitesseMax) {
        super(nom, prix);
        this.compagnie = compagnie;
        this.vitesseMax = vitesseMax;
    }

    @Override
    public void emettreSon() {
        System.out.println("L'avion fait un bruit de moteur puissant.");
    }

    @Override
    public void afficherInformations() {
        System.out.println("Avion{" + informationsBase() + ", compagnie='" + compagnie
                + "', vitesseMax=" + vitesseMax + "}");
    }
}
