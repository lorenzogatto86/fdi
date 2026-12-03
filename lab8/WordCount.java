import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

// Conta il numero di righe e parole di un file di testo usando due Scanner:
// uno esterno per leggere riga per riga e uno interno per tokenizzare le parole.
public class WordCount {
    public static void main(String[] args) {
        String nomeFile;

        if (args.length > 0) {
            nomeFile = args[0];
        } else {
            Scanner tastiera = new Scanner(System.in);
            System.out.print("Inserisci il nome del file di testo: ");
            nomeFile = tastiera.nextLine();
            tastiera.close();
        }

        int righe = 0;
        int parole = 0;

        try (Scanner fileScanner = new Scanner(new File(nomeFile))) {
            while (fileScanner.hasNextLine()) {
                String riga = fileScanner.nextLine();
                righe++;

                // Tokenizza la singola riga separando le parole sugli spazi bianchi
                try (Scanner rigaScanner = new Scanner(riga)) {
                    while (rigaScanner.hasNext()) {
                        rigaScanner.next();
                        parole++;
                    }
                }
            }

            System.out.println("File: " + nomeFile);
            System.out.println("Righe: " + righe);
            System.out.println("Parole: " + parole);
        } catch (FileNotFoundException e) {
            System.out.println("Errore: file non trovato (" + nomeFile + ")");
        }
    }
}
