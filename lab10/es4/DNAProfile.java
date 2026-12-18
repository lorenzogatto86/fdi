import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Programma eseguibile per la profilazione del DNA tramite analisi delle STR
 * (Short Tandem Repeats).
 *
 * Utilizzo da riga di comando:
 *     java DNAProfile <fileProfile> <fileDNA>
 *
 * Il programma e' generalizzato per gestire un numero arbitrario di STR
 * e un numero arbitrario di indagati presenti nel file dei profili.
 */
public class DNAProfile {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Uso corretto: java DNAProfile <fileProfile> <fileDNA>");
            return;
        }

        String fileProfile = args[0];
        String fileDNA = args[1];

        try {
            // 1. Carica l'elenco delle STR (prima riga) e i profili degli indagati
            List<Profilo> sospetti = new ArrayList<>();
            String[] strs = caricaDatabase(fileProfile, sospetti);

            if (strs.length == 0) {
                System.err.println("Il file dei profili non contiene alcuna STR valida.");
                return;
            }

            // 2. Carica la sequenza di DNA trovata sulla scena del crimine
            String dna = caricaSequenzaDNA(fileDNA);

            // 3. Per ogni STR del database, calcola la sequenza piu' lunga
            //    di ripetizioni consecutive nel campione di DNA
            int[] conteggiCampione = new int[strs.length];
            for (int i = 0; i < strs.length; i++) {
                conteggiCampione[i] = calcolaMaxRipetizioni(dna, strs[i]);
            }

            // 4. Confronta il profilo ottenuto con tutti i sospetti nel database
            String colpevole = trovaMatch(sospetti, conteggiCampione);

            if (colpevole != null) {
                System.out.println(colpevole);
            } else {
                System.out.println("nessun match trovato");
            }

        } catch (FileNotFoundException e) {
            System.err.println("Errore: file non trovato (" + e.getMessage() + ")");
        } catch (IllegalArgumentException e) {
            System.err.println("Errore nel formato del file dei profili: " + e.getMessage());
        }
    }

    /**
     * Legge il file dei profili:
     * - la prima riga non vuota contiene "name" seguito dalle sequenze STR;
     * - le righe successive contengono il nome dell'indagato seguito dai conteggi interi.
     * Popola la lista 'sospetti' e restituisce l'array delle STR estratte dall'intestazione.
     */
    private static String[] caricaDatabase(String filePath, List<Profilo> sospetti)
            throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(filePath))) {
            // Cerca la prima riga non vuota (intestazione)
            String headerLine = null;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    headerLine = line;
                    break;
                }
            }

            if (headerLine == null) {
                return new String[0];
            }

            // Supporta separatori sia a spazi/tab che eventuali virgole
            String[] headerTokens = headerLine.split("[\\s,]+");
            if (headerTokens.length < 2) {
                throw new IllegalArgumentException("Intestazione priva di sequenze STR.");
            }

            int numSTR = headerTokens.length - 1;
            String[] strs = new String[numSTR];
            for (int i = 0; i < numSTR; i++) {
                strs[i] = headerTokens[i + 1];
            }

            // Legge tutti i profili degli indagati nelle righe rimanenti
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] tokens = line.split("[\\s,]+");
                if (tokens.length != numSTR + 1) {
                    throw new IllegalArgumentException(
                            "Numero di colonne non valido nella riga: " + line);
                }

                String nome = tokens[0];
                int[] conteggi = new int[numSTR];
                for (int i = 0; i < numSTR; i++) {
                    conteggi[i] = Integer.parseInt(tokens[i + 1]);
                }

                sospetti.add(new Profilo(nome, conteggi));
            }

            return strs;
        }
    }

    /**
     * Legge l'intera sequenza di DNA dal file specificato, concatenando
     * eventuali righe multiple e rimuovendo gli spazi bianchi.
     */
    private static String caricaSequenzaDNA(String filePath) throws FileNotFoundException {
        StringBuilder sb = new StringBuilder();
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine().trim());
            }
        }
        return sb.toString();
    }

    /**
     * Calcola il numero massimo di ripetizioni CONSECUTIVE della sotto-stringa 'str'
     * all'interno della sequenza 'dna'.
     *
     * Come funziona l'algoritmo:
     * Per ogni possibile posizione iniziale 'i' nella stringa 'dna', si verifica se
     * a partire da 'i' compare la STR. In caso affermativo, si conta quante volte
     * la STR si ripete immediatamente di seguito avanzando di str.length() caratteri
     * alla volta. Riprovando da ogni 'i' (anziche' saltare blocchi) si gestiscono
     * correttamente anche i prefissi parziali sovrapposti (es. "AGAGATAGAT" per "AGAT").
     */
    public static int calcolaMaxRipetizioni(String dna, String str) {
        int strLen = str.length();
        int dnaLen = dna.length();

        if (strLen == 0 || dnaLen < strLen) {
            return 0;
        }

        int maxRun = 0;

        for (int i = 0; i <= dnaLen - strLen; i++) {
            int currentRun = 0;
            int pos = i;

            // Conta le occorrenze consecutive di 'str' a partire dalla posizione i
            while (pos + strLen <= dnaLen && dna.substring(pos, pos + strLen).equals(str)) {
                currentRun++;
                pos += strLen;
            }

            if (currentRun > maxRun) {
                maxRun = currentRun;
            }
        }

        return maxRun;
    }

    /**
     * Cerca nella lista dei sospetti un profilo i cui conteggi STR
     * corrispondano esattamente a quelli del campione.
     *
     * @return il nome dell'indagato corrispondente, oppure null se non esiste alcun match
     */
    private static String trovaMatch(List<Profilo> sospetti, int[] conteggiCampione) {
        for (Profilo profilo : sospetti) {
            if (profilo.matches(conteggiCampione)) {
                return profilo.getNome();
            }
        }
        return null;
    }
}
