package tp1.exercice7;

public class GestionPaiementApp {
    public static void main(String[] args) {
        Commande commandeCarte = new Commande(250.00, new CarteCredit("1234567812345678"));
        Commande commandePayPal = new Commande(99.99, new PayPal("client@example.com"));

        commandeCarte.processPayment();
        commandePayPal.processPayment();
    }
}
