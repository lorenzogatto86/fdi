import java.util.Scanner;

/**
 * Esercizio 3 - Programma di collaudo per la classe Square.
 * Legge da standard input due triple (x y side) per creare due quadrati, li stampa
 * in ordine crescente di area, legge due coppie (width height) per ridimensionarli
 * tramite setSize(int, int) e li ristampa ordinati per area (o segnala l'errore).
 */
public class SquareTester {

    /**
     * Stampa i due quadrati in ordine crescente di area (prima quello piu' piccolo).
     */
    private static void printOrderedByArea(Square s1, Square s2) {
        if (s1.getArea() <= s2.getArea()) {
            System.out.println("1) " + s1 + " | area = " + s1.getArea());
            System.out.println("2) " + s2 + " | area = " + s2.getArea());
        } else {
            System.out.println("1) " + s2 + " | area = " + s2.getArea());
            System.out.println("2) " + s1 + " | area = " + s1.getArea());
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        try {
            // Lettura della prima tripla: coordinate centro (x, y) e lato del primo quadrato
            System.out.print("Inserisci x y lato per il primo quadrato: ");
            int x1 = in.nextInt();
            int y1 = in.nextInt();
            int side1 = in.nextInt();

            // Lettura della seconda tripla: coordinate centro (x, y) e lato del secondo quadrato
            System.out.print("Inserisci x y lato per il secondo quadrato: ");
            int x2 = in.nextInt();
            int y2 = in.nextInt();
            int side2 = in.nextInt();

            Square sq1 = new Square(x1, y1, side1);
            Square sq2 = new Square(x2, y2, side2);

            System.out.println("\nQuadrati iniziali in ordine crescente di area:");
            printOrderedByArea(sq1, sq2);

            // Lettura delle nuove dimensioni (width height) per ciascun quadrato
            System.out.print("\nInserisci nuovi width height per il primo quadrato: ");
            int w1 = in.nextInt();
            int h1 = in.nextInt();

            System.out.print("Inserisci nuovi width height per il secondo quadrato: ");
            int w2 = in.nextInt();
            int h2 = in.nextInt();

            // Ridimensionamento tramite il metodo sovrascritto setSize(int, int)
            sq1.setSize(w1, h1);
            sq2.setSize(w2, h2);

            System.out.println("\nQuadrati ridimensionati in ordine crescente di area:");
            printOrderedByArea(sq1, sq2);

        } catch (IllegalArgumentException e) {
            // Gestione dell'errore nel caso width != height o dimensioni negative
            System.err.println("\nErrore durante l'operazione sui quadrati: " + e.getMessage());
        } finally {
            in.close();
        }
    }
}
