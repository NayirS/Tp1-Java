import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            System.out.print("Entrez le premier nombre : ");
            double a = scanner.nextDouble();

            System.out.print("Entrez l'opérateur (+, -, *, /) : ");
            char op = scanner.next().charAt(0);

            System.out.print("Entrez le second nombre : ");
            double b = scanner.nextDouble();

            double resultat = calculer(a, b, op);

            if (!Double.isNaN(resultat)) {
                System.out.println("Résultat : " + resultat);
            } else {
                System.out.println("Opérateur invalide !");
            }

            System.out.print("Voulez-vous continuer ? (o/n) : ");
            char reponse = scanner.next().charAt(0);
            if (reponse == 'n' || reponse == 'N') {
                continuer = false;
            }
        }

        scanner.close();
        System.out.println("Au revoir !");
    }

    public static double calculer(double a, double b, char op) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> Double.NaN;
        };
    }
}
