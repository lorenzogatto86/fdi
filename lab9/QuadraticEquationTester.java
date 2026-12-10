import java.util.Scanner;

/**
 * Esercizio 2 (ripasso) - Programma di collaudo per QuadraticEquation.
 * Legge da standard input i coefficienti a, b, c e stampa le soluzioni reali
 * gestendo anche tutti i casi degeneri.
 */
public class QuadraticEquationTester {

    /**
     * Legge un valore double da Scanner accettando sia il punto sia la virgola
     * come separatore decimale, ripetendo la richiesta in caso di input non valido.
     */
    private static double readDouble(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String token = in.next().replace(',', '.');
            try {
                return Double.parseDouble(token);
            } catch (NumberFormatException e) {
                System.out.println("Valore non valido, inserisci un numero reale.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Risoluzione dell'equazione ax^2 + bx + c = 0");
        double a = readDouble(in, "Inserisci a: ");
        double b = readDouble(in, "Inserisci b: ");
        double c = readDouble(in, "Inserisci c: ");

        QuadraticEquation eq = new QuadraticEquation(a, b, c);
        System.out.println("Equazione: " + eq);

        // Valutazione dei vari casi (degeneri e generali)
        if (eq.hasInfiniteSolutions()) {
            System.out.println("L'equazione e' indeterminata: ha infinite soluzioni reali.");
        } else if (!eq.hasSolutions()) {
            System.out.println("L'equazione non ha soluzioni reali.");
        } else if (eq.hasSingleSolution()) {
            if (eq.getA() == 0.0) {
                System.out.println("Caso degenere (equazione di primo grado) - unica soluzione:");
            } else {
                System.out.println("Discriminante nullo - due soluzioni reali coincidenti:");
            }
            System.out.println("x = " + eq.getSolution1());
        } else {
            System.out.println("L'equazione ha due soluzioni reali distinte:");
            System.out.println("x1 = " + eq.getSolution1());
            System.out.println("x2 = " + eq.getSolution2());
        }

        in.close();
    }
}
