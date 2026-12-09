package tp1.exercice1;

public class Personne {
    private final String nom;
    private final String prenom;
    private final String email;
    private final String tel;
    private final int age;

    public Personne(String nom, String prenom, String email, String tel, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.tel = tel;
        this.age = age;
    }

    @Override
    public String toString() {
        return "nom='" + nom + "', prenom='" + prenom + "', email='" + email
                + "', tel='" + tel + "', age=" + age;
    }
}
