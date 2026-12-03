import java.util.Random;

// Classe di analisi sperimentale per confrontare i tempi di esecuzione di
// Selection Sort, Merge Sort e Insertion Sort sullo stesso input.
// Uso: java SortingTester <n> [random|crescente|decrescente|tutti]
public class SortingTester {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Uso: java SortingTester <n> [random|crescente|decrescente|tutti]");
            return;
        }

        int n;
        try {
            n = Integer.parseInt(args[0]);
            if (n < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Errore: il parametro n deve essere un intero non negativo.");
            return;
        }

        String modalita = (args.length >= 2) ? args[1].toLowerCase() : "random";

        if (modalita.equals("tutti")) {
            eseguiConfronto("RANDOM (1..100)", generaArrayRandom(n));
            eseguiConfronto("CRESCENTE (0..n-1)", generaArrayCrescente(n));
            eseguiConfronto("DECRESCENTE (n-1..0)", generaArrayDecrescente(n));
        } else if (modalita.equals("crescente")) {
            eseguiConfronto("CRESCENTE (0..n-1)", generaArrayCrescente(n));
        } else if (modalita.equals("decrescente")) {
            eseguiConfronto("DECRESCENTE (n-1..0)", generaArrayDecrescente(n));
        } else {
            eseguiConfronto("RANDOM (1..100)", generaArrayRandom(n));
        }
    }

    private static int[] generaArrayRandom(int n) {
        Random rand = new Random();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = rand.nextInt(100) + 1;
        }
        return a;
    }

    private static int[] generaArrayCrescente(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = i;
        }
        return a;
    }

    private static int[] generaArrayDecrescente(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = n - 1 - i;
        }
        return a;
    }

    // Crea ogni volta una nuova IntArrayList a partire dallo stesso array A
    // per garantire che tutti e tre gli algoritmi ricevano lo stesso identico input.
    private static void eseguiConfronto(String etichetta, int[] a) {
        int n = a.length;
        System.out.println("=== Modalita': " + etichetta + " | n = " + n + " ===");

        // 1. Selection Sort
        IntArrayList listSelection = new IntArrayList(a);
        if (n <= 20) {
            System.out.println("[SelectionSort] Originale: " + listSelection);
        }
        long start = System.currentTimeMillis();
        listSelection.selectionSort();
        long end = System.currentTimeMillis();
        if (n <= 20) {
            System.out.println("[SelectionSort] Ordinato:  " + listSelection);
        }
        System.out.println("Tempo SelectionSort: " + (end - start) + " ms");

        // 2. Merge Sort
        IntArrayList listMerge = new IntArrayList(a);
        if (n <= 20) {
            System.out.println("[MergeSort]     Originale: " + listMerge);
        }
        start = System.currentTimeMillis();
        listMerge.mergeSort();
        end = System.currentTimeMillis();
        if (n <= 20) {
            System.out.println("[MergeSort]     Ordinato:  " + listMerge);
        }
        System.out.println("Tempo MergeSort:     " + (end - start) + " ms");

        // 3. Insertion Sort
        IntArrayList listInsertion = new IntArrayList(a);
        if (n <= 20) {
            System.out.println("[InsertionSort] Originale: " + listInsertion);
        }
        start = System.currentTimeMillis();
        listInsertion.insertionSort();
        end = System.currentTimeMillis();
        if (n <= 20) {
            System.out.println("[InsertionSort] Ordinato:  " + listInsertion);
        }
        System.out.println("Tempo InsertionSort: " + (end - start) + " ms");
        System.out.println();
    }
}
