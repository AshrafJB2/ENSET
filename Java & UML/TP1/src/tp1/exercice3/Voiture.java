package tp1.exercice3;

public class Voiture extends Vehicule {
    private final String modele;
    private final int annee;

    public Voiture(String nom, double prix, String modele, int annee) {
        super(nom, prix);
        this.modele = modele;
        this.annee = annee;
    }

    @Override
    public void emettreSon() {
        System.out.println("La voiture vrombit.");
    }

    @Override
    public void afficherInformations() {
        System.out.println("Voiture{" + informationsBase() + ", modele='" + modele + "', annee=" + annee + "}");
    }
}
