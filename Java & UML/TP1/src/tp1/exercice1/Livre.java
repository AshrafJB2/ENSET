package tp1.exercice1;

public class Livre {
    private final int ISBN;
    private final String titre;
    private final Auteur auteur;

    public Livre(int ISBN, String titre, Auteur auteur) {
        this.ISBN = ISBN;
        this.titre = titre;
        this.auteur = auteur;
    }

    @Override
    public String toString() {
        return "Livre{ISBN=" + ISBN + ", titre='" + titre + "', auteur=" + auteur + "}";
    }
}
