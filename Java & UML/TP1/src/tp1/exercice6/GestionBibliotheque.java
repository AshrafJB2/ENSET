package tp1.exercice6;

public class GestionBibliotheque {
    public static void main(String[] args) {
        Utilisateur utilisateur = new Utilisateur("Nadia");
        Empruntable livre = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry");
        Empruntable dvd = new DVD("Le Voyage de Chihiro", "Hayao Miyazaki");

        utilisateur.emprunterObjet(livre);
        utilisateur.emprunterObjet(dvd);
        livre.retourner();
    }
}
