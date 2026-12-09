package tp1.exercice3;

public class Vehicule {
    private final String nom;
    private final double prix;

    public Vehicule(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public void emettreSon() {
        System.out.println("Le véhicule émet un son inconnu.");
    }

    protected String informationsBase() {
        return "nom='" + nom + "', prix=" + prix;
    }

    public void afficherInformations() {
        System.out.println(informationsBase());
    }
}
