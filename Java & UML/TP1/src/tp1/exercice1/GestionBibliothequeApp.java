package tp1.exercice1;

public class GestionBibliothequeApp {
    public static void main(String[] args) {
        Adherent adherent = new Adherent(
                "Alaoui", "Sara", "sara@example.com", "0600000000", 21, 1001);
        Auteur auteur = new Auteur(
                "Maalouf", "Amin", "amin@example.com", "0611111111", 76, 501);
        Livre livre = new Livre(123456, "Les Identités meurtrières", auteur);

        System.out.println(adherent);
        System.out.println(livre);
    }
}
