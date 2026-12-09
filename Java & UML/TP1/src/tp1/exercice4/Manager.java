package tp1.exercice4;

public class Manager extends Employe {
    private final String service;

    public Manager(String nom, String prenom, String email, String telephone,
                   double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }

    @Override
    public double calculerSalire() {
        return salaire * 1.20;
    }

    @Override
    public String toString() {
        return "Manager{nom='" + nom + "', prenom='" + prenom + "', salaire="
                + String.format(java.util.Locale.ROOT, "%.2f", calculerSalire())
                + ", service='" + service + "'}";
    }
}
