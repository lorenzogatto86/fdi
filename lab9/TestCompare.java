import java.util.Random;

/**
 * Esercizio 2 - Classe di collaudo per BankAccount (Comparable) e ArrayAlgorithms.
 * Crea 10 conti bancari con saldo casuale tra 1 e 1000 euro, li stampa nell'ordine
 * originale e verifica tutti gli algoritmi di ordinamento (su copie indipendenti)
 * e di ricerca.
 */
public class TestCompare {

    private static final int NUM_ACCOUNTS = 10;

    /**
     * Crea una copia superficiale (nuovo array con gli stessi riferimenti)
     * in modo da non alterare l'array originale prima degli altri ordinamenti.
     */
    private static BankAccount[] copyArray(BankAccount[] original) {
        BankAccount[] copy = new BankAccount[original.length];
        System.arraycopy(original, 0, copy, 0, original.length);
        return copy;
    }

    /**
     * Stampa il contenuto di un array di BankAccount con un'intestazione.
     */
    private static void printAccounts(String title, BankAccount[] accounts) {
        System.out.println("=== " + title + " ===");
        for (int i = 0; i < accounts.length; i++) {
            System.out.printf("[%d] %s%n", i, accounts[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Random random = new Random();
        BankAccount[] accounts = new BankAccount[NUM_ACCOUNTS];

        // Inizializzazione dell'array con 10 saldi casuali compresi tra 1.00 e 1000.00 euro
        for (int i = 0; i < accounts.length; i++) {
            // Genera un valore tra 1.00 e 1000.00 arrotondato ai centesimi
            double balance = Math.round((1.0 + random.nextDouble() * 999.0) * 100.0) / 100.0;
            accounts[i] = new BankAccount(balance);
        }

        // Visualizza i conti nell'ordine di creazione
        printAccounts("Ordine originale", accounts);

        // 1. Ordinamento con Selection Sort su una copia dell'array originale
        BankAccount[] copyForSelection = copyArray(accounts);
        ArrayAlgorithms.selectionSort(copyForSelection);
        printAccounts("Dopo Selection Sort", copyForSelection);

        // 2. Ordinamento con Insertion Sort su una nuova copia dell'array originale
        BankAccount[] copyForInsertion = copyArray(accounts);
        ArrayAlgorithms.insertionSort(copyForInsertion);
        printAccounts("Dopo Insertion Sort", copyForInsertion);

        // 3. Ordinamento con Merge Sort su una nuova copia dell'array originale
        BankAccount[] copyForMerge = copyArray(accounts);
        ArrayAlgorithms.mergeSort(copyForMerge);
        printAccounts("Dopo Merge Sort", copyForMerge);

        // Collaudo rapido dei metodi di ricerca (linearSearch e binarySearch)
        BankAccount existingTarget = new BankAccount(accounts[3].getBalance());
        BankAccount missingTarget = new BankAccount(2500.00); // Fuori dall'intervallo [1, 1000]

        System.out.println("=== Test Ricerca ===");
        System.out.println("Target presente: " + existingTarget);
        System.out.println("linearSearch (array originale): indice = "
                + ArrayAlgorithms.linearSearch(accounts, existingTarget));
        System.out.println("binarySearch (array ordinato):  indice = "
                + ArrayAlgorithms.binarySearch(copyForMerge, existingTarget));

        System.out.println("Target assente:  " + missingTarget);
        System.out.println("linearSearch (array originale): indice = "
                + ArrayAlgorithms.linearSearch(accounts, missingTarget));
        System.out.println("binarySearch (array ordinato):  indice = "
                + ArrayAlgorithms.binarySearch(copyForMerge, missingTarget));
    }
}
