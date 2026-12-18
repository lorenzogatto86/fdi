import java.util.Scanner;

/**
 * Programma di test per la classe Interruttore.
 * Crea due interruttori collegati alla stessa lampadina condivisa e permette
 * all'utente di azionarli iterativamente fino all'inserimento di 0.
 */
public class TestInterruttore {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Interruttore interruttore1 = new Interruttore();
        Interruttore interruttore2 = new Interruttore();

        System.out.println("Stato iniziale:");
        stampaStato(interruttore1, interruttore2);

        int scelta = -1;
        while (scelta != 0) {
            System.out.print("\nSu quale interruttore vuoi agire? (1, 2 oppure 0 per uscire): ");

            if (!in.hasNextInt()) {
                System.out.println("Input non valido: inserisci un numero intero (0, 1 o 2).");
                in.next(); // scarta il token non valido
                continue;
            }

            scelta = in.nextInt();

            if (scelta == 1) {
                interruttore1.changeStatus();
                stampaStato(interruttore1, interruttore2);
            } else if (scelta == 2) {
                interruttore2.changeStatus();
                stampaStato(interruttore1, interruttore2);
            } else if (scelta == 0) {
                System.out.println("Programma terminato.");
            } else {
                System.out.println("Scelta non valida: inserisci 1, 2 oppure 0.");
            }
        }

        in.close();
    }

    /**
     * Stampa lo stato corrente di entrambi gli interruttori e della lampadina condivisa.
     */
    private static void stampaStato(Interruttore i1, Interruttore i2) {
        System.out.println("Interruttore 1: " + i1.printStatus());
        System.out.println("Interruttore 2: " + i2.printStatus());
        // Lo stato della lampadina e' identico interrogando i1 oppure i2 perche' e' static
        String statoLampadina = i1.isBulbOn() ? "accesa" : "spenta";
        System.out.println("Lampadina: " + statoLampadina);
    }
}
