package tp1.exercice7;

public class CarteCredit extends Paiement {
    private final String numeroCarte;

    public CarteCredit(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " effectué par carte se terminant par "
                + derniersChiffres() + ".");
    }

    private String derniersChiffres() {
        return numeroCarte.length() <= 4
                ? numeroCarte
                : numeroCarte.substring(numeroCarte.length() - 4);
    }
}
