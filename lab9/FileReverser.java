import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Esercizio 1 - Ripasso I/O su file.
 * Legge da standard input i nomi di un file di input e di un file di output,
 * quindi legge le righe del file di input e le scrive rovesciate sul file di output.
 */
public class FileReverser {

    /**
     * Metodo statico che restituisce la stringa ricevuta in ingresso rovesciata.
     *
     * @param line la stringa da invertire
     * @return la stringa rovesciata (o stringa vuota se line e' null)
     */
    public static String reverseString(String line) {
        if (line == null) {
            return "";
        }

        // Usiamo StringBuilder per costruire la stringa invertita in tempo lineare O(n)
        StringBuilder reversed = new StringBuilder(line.length());
        // Ciclo all'indietro dall'ultimo carattere fino al primo (indice 0)
        for (int i = line.length() - 1; i >= 0; i--) {
            reversed.append(line.charAt(i));
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.print("Inserisci il nome del file di input: ");
        String inputFileName = console.nextLine().trim();

        System.out.print("Inserisci il nome del file di output: ");
        String outputFileName = console.nextLine().trim();

        // Try-with-resources chiude automaticamente tutti gli stream al termine del blocco
        try (
            FileReader reader = new FileReader(inputFileName);
            Scanner fileIn = new Scanner(reader);
            PrintWriter fileOut = new PrintWriter(new FileWriter(outputFileName))
        ) {
            int lineCount = 0;

            // Ciclo di lettura: finche' il file contiene altre righe, le invertiamo e le scriviamo
            while (fileIn.hasNextLine()) {
                String line = fileIn.nextLine();
                String reversedLine = reverseString(line);
                fileOut.println(reversedLine);
                lineCount++;
            }

            System.out.println("Operazione completata: " + lineCount
                    + " righe invertite scritte in '" + outputFileName + "'.");

        } catch (FileNotFoundException e) {
            // Gestione specifica quando il file di input non esiste o non e' apribile
            System.err.println("Errore: file non trovato o impossibile da aprire -> " + e.getMessage());
        } catch (IOException e) {
            // Gestione di eventuali altri errori di lettura o scrittura su disco
            System.err.println("Errore di I/O durante l'elaborazione dei file: " + e.getMessage());
        } finally {
            console.close();
        }
    }
}
