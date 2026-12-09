package tp1.exercice5;

public class FiguresApp {
    public static void main(String[] args) {
        Figure[] figures = {
            new Cercle("Cercle", 3),
            new Rectangle("Rectangle", 5, 2),
            new Triangle("Triangle", 3, 4, 5)
        };

        for (Figure figure : figures) {
            figure.afficherDetails();
        }
    }
}
