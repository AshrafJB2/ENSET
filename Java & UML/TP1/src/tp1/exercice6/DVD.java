package tp1.exercice6;

public class DVD implements Empruntable {
    private final String titre;
    private final String realisateur;
    private boolean emprunte;

    public DVD(String titre, String realisateur) {
        this.titre = titre;
        this.realisateur = realisateur;
    }

    @Override
    public void emprunter() {
        if (emprunte) {
            System.out.println("Le DVD \"" + titre + "\" est déjà emprunté.");
            return;
        }
        emprunte = true;
        System.out.println("DVD emprunté : " + titre + " (réalisateur : " + realisateur + ").");
    }

    @Override
    public void retourner() {
        if (!emprunte) {
            System.out.println("Le DVD \"" + titre + "\" n'est pas emprunté.");
            return;
        }
        emprunte = false;
        System.out.println("DVD retourné : " + titre + ".");
    }
}
