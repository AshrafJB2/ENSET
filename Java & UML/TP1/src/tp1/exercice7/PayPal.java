package tp1.exercice7;

public class PayPal extends Paiement {
    private final String email;

    public PayPal(String email) {
        this.email = email;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " effectué avec PayPal pour " + email + ".");
    }
}
