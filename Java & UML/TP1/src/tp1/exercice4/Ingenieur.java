package tp1.exercice4;

public class Ingenieur extends Employe {
    private final String specialite;

    public Ingenieur(String nom, String prenom, String email, String telephone,
                     double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }

    @Override
    public double calculerSalire() {
        return salaire * 1.15;
    }

    @Override
    public String toString() {
        return "Ingenieur{nom='" + nom + "', prenom='" + prenom + "', salaire="
                + String.format(java.util.Locale.ROOT, "%.2f", calculerSalire())
                + ", specialite='" + specialite + "'}";
    }
}
