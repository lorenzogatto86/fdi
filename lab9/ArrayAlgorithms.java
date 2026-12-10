/**
 * Esercizio 2 - Algoritmi di ordinamento e ricerca su array di oggetti Comparable.
 * Contiene le versioni Comparable di:
 * - selectionSort
 * - insertionSort
 * - mergeSort
 * - linearSearch
 * - binarySearch
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public class ArrayAlgorithms {

    // Costruttore privato: classe di utilita' con soli metodi statici
    private ArrayAlgorithms() {
    }

    /**
     * Ordina l'array in ordine crescente usando Selection Sort.
     * Complessita': O(n^2) in tutti i casi.
     *
     * @param a l'array di elementi Comparable da ordinare in-place
     */
    public static void selectionSort(Comparable[] a) {
        if (a == null || a.length < 2) {
            return;
        }

        // Ciclo esterno: ad ogni iterazione fissiamo l'elemento corretto in posizione i
        for (int i = 0; i < a.length - 1; i++) {
            int minPos = findMinPos(a, i);
            if (minPos != i) {
                swap(a, i, minPos);
            }
        }
    }

    /**
     * Trova l'indice dell'elemento minimo nel sotto-array a[from..a.length-1].
     */
    private static int findMinPos(Comparable[] a, int from) {
        int minPos = from;
        // Scansioniamo la parte non ancora ordinata alla ricerca del minimo
        for (int j = from + 1; j < a.length; j++) {
            if (a[j].compareTo(a[minPos]) < 0) {
                minPos = j;
            }
        }
        return minPos;
    }

    /**
     * Scambia gli elementi nelle posizioni i e j dell'array.
     */
    private static void swap(Comparable[] a, int i, int j) {
        Comparable temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    /**
     * Ordina l'array in ordine crescente usando Insertion Sort.
     * Complessita': O(n) nel caso migliore (gia' ordinato), O(n^2) nel caso peggiore.
     *
     * @param a l'array di elementi Comparable da ordinare in-place
     */
    public static void insertionSort(Comparable[] a) {
        if (a == null || a.length < 2) {
            return;
        }

        // Ciclo esterno: considera a[i] da inserire nella parte gia' ordinata a[0..i-1]
        for (int i = 1; i < a.length; i++) {
            Comparable current = a[i];
            int j = i;

            // Ciclo interno: sposta a destra gli elementi maggiori di current
            while (j > 0 && a[j - 1].compareTo(current) > 0) {
                a[j] = a[j - 1];
                j--;
            }
            // Inserisce current nella posizione corretta trovata
            a[j] = current;
        }
    }

    /**
     * Ordina l'array in ordine crescente usando Merge Sort (divide et impera).
     * Complessita': O(n log n) in tutti i casi.
     *
     * @param a l'array di elementi Comparable da ordinare
     */
    public static void mergeSort(Comparable[] a) {
        // Caso base della ricorsione: un array di 0 o 1 elementi e' gia' ordinato
        if (a == null || a.length < 2) {
            return;
        }

        int mid = a.length / 2;
        Comparable[] left = new Comparable[mid];
        Comparable[] right = new Comparable[a.length - mid];

        // Divide l'array originale in due meta'
        System.arraycopy(a, 0, left, 0, left.length);
        System.arraycopy(a, mid, right, 0, right.length);

        // Ordina ricorsivamente ciascuna meta'
        mergeSort(left);
        mergeSort(right);

        // Fonde le due meta' ordinate nell'array originale
        merge(a, left, right);
    }

    /**
     * Fonde due array ordinati (left e right) dentro l'array destinazione a.
     */
    private static void merge(Comparable[] a, Comparable[] left, Comparable[] right) {
        int iLeft = 0;
        int iRight = 0;
        int iDest = 0;

        // Confronta gli elementi in testa ai due array e copia il piu' piccolo
        while (iLeft < left.length && iRight < right.length) {
            if (left[iLeft].compareTo(right[iRight]) <= 0) {
                a[iDest++] = left[iLeft++];
            } else {
                a[iDest++] = right[iRight++];
            }
        }

        // Copia eventuali elementi residui della meta' sinistra
        while (iLeft < left.length) {
            a[iDest++] = left[iLeft++];
        }

        // Copia eventuali elementi residui della meta' destra
        while (iRight < right.length) {
            a[iDest++] = right[iRight++];
        }
    }

    /**
     * Ricerca lineare (sequenziale) di un elemento in un array (anche non ordinato).
     * Complessita': O(n).
     *
     * @param a      l'array in cui cercare
     * @param target l'elemento da cercare
     * @return l'indice della prima occorrenza trovata, oppure -1 se assente
     */
    public static int linearSearch(Comparable[] a, Comparable target) {
        if (a == null || target == null) {
            return -1;
        }

        // Esamina sequenzialmente tutti gli elementi dell'array
        for (int i = 0; i < a.length; i++) {
            if (a[i].compareTo(target) == 0) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Ricerca binaria di un elemento in un array GIA' ORDINATO in senso crescente.
     * Complessita': O(log n).
     *
     * @param a      l'array ordinato in cui cercare
     * @param target l'elemento da cercare
     * @return un indice dell'elemento cercato, oppure -1 se assente
     */
    public static int binarySearch(Comparable[] a, Comparable target) {
        if (a == null || target == null) {
            return -1;
        }

        int low = 0;
        int high = a.length - 1;

        // Ad ogni iterazione dimezza l'intervallo di ricerca [low..high]
        while (low <= high) {
            int mid = low + (high - low) / 2; // Evita possibile overflow rispetto a (low + high) / 2
            int cmp = a[mid].compareTo(target);

            if (cmp == 0) {
                return mid; // Elemento trovato
            } else if (cmp < 0) {
                low = mid + 1; // Cerca nella meta' destra
            } else {
                high = mid - 1; // Cerca nella meta' sinistra
            }
        }
        return -1;
    }
}
