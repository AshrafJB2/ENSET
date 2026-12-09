package tp1.exercice5;

public class Triangle extends Figure {
    private final double coteA;
    private final double coteB;
    private final double coteC;

    public Triangle(String nom, double coteA, double coteB, double coteC) {
        super(nom);
        if (coteA <= 0 || coteB <= 0 || coteC <= 0
                || coteA + coteB <= coteC
                || coteA + coteC <= coteB
                || coteB + coteC <= coteA) {
            throw new IllegalArgumentException("Les côtés doivent former un triangle valide.");
        }
        this.coteA = coteA;
        this.coteB = coteB;
        this.coteC = coteC;
    }

    @Override
    public double calculerAire() {
        double demiPerimetre = calculerPerimetre() / 2;
        return Math.sqrt(demiPerimetre * (demiPerimetre - coteA)
                * (demiPerimetre - coteB) * (demiPerimetre - coteC));
    }

    @Override
    public double calculerPerimetre() {
        return coteA + coteB + coteC;
    }
}
