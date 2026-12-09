package tp1.exercice6;

public class Livre implements Empruntable {
    private final String titre;
    private final String auteur;
    private boolean emprunte;

    public Livre(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
    }

    @Override
    public void emprunter() {
        if (emprunte) {
            System.out.println("Le livre \"" + titre + "\" est déjà emprunté.");
            return;
        }
        emprunte = true;
        System.out.println("Livre emprunté : " + titre + " (auteur : " + auteur + ").");
    }

    @Override
    public void retourner() {
        if (!emprunte) {
            System.out.println("Le livre \"" + titre + "\" n'est pas emprunté.");
            return;
        }
        emprunte = false;
        System.out.println("Livre retourné : " + titre + ".");
    }
}
