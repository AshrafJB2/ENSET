package tp1.exercice6;

public class Utilisateur {
    private final String nom;

    public Utilisateur(String nom) {
        this.nom = nom;
    }

    public void emprunterObjet(Empruntable objet) {
        System.out.println(nom + " demande un emprunt.");
        objet.emprunter();
    }
}
