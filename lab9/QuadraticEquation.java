/**
 * Esercizio 2 (ripasso) - Progettazione di classi.
 * Modella un'equazione di secondo grado nella forma ax^2 + bx + c = 0.
 *
 * Scelte di progetto:
 * - Classe IMMUTABILE: i coefficienti a, b, c sono final e non esistono metodi
 *   modificatori, garantendo coerenza dello stato per tutta la vita dell'oggetto.
 * - Metodi di accesso per ispezionare coefficienti e discriminante.
 * - Gestione completa dei casi degeneri:
 *     * a = 0, b = 0, c = 0  -> infinite soluzioni (indeterminata)
 *     * a = 0, b = 0, c != 0 -> nessuna soluzione (impossibile)
 *     * a = 0, b != 0        -> equazione di primo grado (una soluzione)
 */
public class QuadraticEquation {

    private final double a;
    private final double b;
    private final double c;

    /**
     * Costruisce un'equazione di secondo grado ax^2 + bx + c = 0.
     *
     * @param a coefficiente di x^2
     * @param b coefficiente di x
     * @param c termine noto
     */
    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    /**
     * Restituisce il coefficiente a (termine di secondo grado).
     */
    public double getA() {
        return a;
    }

    /**
     * Restituisce il coefficiente b (termine di primo grado).
     */
    public double getB() {
        return b;
    }

    /**
     * Restituisce il termine noto c.
     */
    public double getC() {
        return c;
    }

    /**
     * Calcola e restituisce il discriminante (delta = b^2 - 4ac).
     */
    public double getDiscriminant() {
        return b * b - 4.0 * a * c;
    }

    /**
     * Verifica se l'equazione e' indeterminata (0 = 0, ovvero a = b = c = 0).
     *
     * @return true se l'equazione ammette infinite soluzioni
     */
    public boolean hasInfiniteSolutions() {
        return a == 0.0 && b == 0.0 && c == 0.0;
    }

    /**
     * Verifica se l'equazione ammette almeno una soluzione reale.
     * Gestisce sia il caso generale (a != 0) sia i casi degeneri (a == 0).
     *
     * @return true se esistono soluzioni reali (una, due o infinite), false altrimenti
     */
    public boolean hasSolutions() {
        if (a == 0.0) {
            // Caso degenere: se b != 0 c'e' una soluzione; se b == 0 c'e' soluzione solo se c == 0
            return b != 0.0 || c == 0.0;
        }
        return getDiscriminant() >= 0.0;
    }

    /**
     * Verifica se l'equazione ammette una sola soluzione reale distinta
     * (equazione degenere di primo grado a = 0, b != 0, oppure delta == 0).
     *
     * @return true se esiste esattamente una soluzione reale distinta
     */
    public boolean hasSingleSolution() {
        if (a == 0.0) {
            return b != 0.0;
        }
        return getDiscriminant() == 0.0;
    }

    /**
     * Restituisce la prima soluzione reale (la minore tra le due nel caso generale).
     * Nel caso degenere di primo grado (a = 0, b != 0) restituisce l'unica soluzione -c/b.
     * Se non esistono soluzioni reali o se sono infinite, restituisce Double.NaN.
     *
     * @return la prima soluzione reale oppure Double.NaN
     */
    public double getSolution1() {
        if (!hasSolutions() || hasInfiniteSolutions()) {
            return Double.NaN;
        }
        if (a == 0.0) {
            return normalizeZero(-c / b);
        }
        double sqrtDelta = Math.sqrt(getDiscriminant());
        double r1 = (-b - sqrtDelta) / (2.0 * a);
        double r2 = (-b + sqrtDelta) / (2.0 * a);
        // Math.min garantisce che getSolution1() sia sempre la soluzione minore anche se a < 0
        return normalizeZero(Math.min(r1, r2));
    }

    /**
     * Restituisce la seconda soluzione reale (la maggiore tra le due nel caso generale).
     * Nel caso degenere di primo grado (a = 0, b != 0) restituisce la stessa unica soluzione -c/b.
     * Se non esistono soluzioni reali o se sono infinite, restituisce Double.NaN.
     *
     * @return la seconda soluzione reale oppure Double.NaN
     */
    public double getSolution2() {
        if (!hasSolutions() || hasInfiniteSolutions()) {
            return Double.NaN;
        }
        if (a == 0.0) {
            return normalizeZero(-c / b);
        }
        double sqrtDelta = Math.sqrt(getDiscriminant());
        double r1 = (-b - sqrtDelta) / (2.0 * a);
        double r2 = (-b + sqrtDelta) / (2.0 * a);
        // Math.max garantisce che getSolution2() sia sempre la soluzione maggiore anche se a < 0
        return normalizeZero(Math.max(r1, r2));
    }

    /**
     * Evita la rappresentazione "-0.0" nei risultati in virgola mobile.
     */
    private static double normalizeZero(double value) {
        return (value == 0.0) ? 0.0 : value;
    }

    @Override
    public String toString() {
        return a + "x^2 + (" + b + ")x + (" + c + ") = 0";
    }
}
