package tp1.exercice4;

public class EmployesApp {
    public static void main(String[] args) {
        Employe ingenieur = new Ingenieur(
                "Bennani", "Yassine", "yassine@example.com", "0622222222", 12000, "Informatique");
        Employe manager = new Manager(
                "Idrissi", "Meryem", "meryem@example.com", "0633333333", 18000, "Développement");

        System.out.println(ingenieur);
        System.out.println(manager);
    }
}
