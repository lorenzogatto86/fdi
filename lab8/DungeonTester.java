import java.util.Scanner;

// Tester interattivo per l'esplorazione di un dungeon 5x5 con equipaggiamenti a terra e mostri.
// Comandi: W (su), A (sinistra), S (giu'), D (destra), Q (esci).
public class DungeonTester {
    private static final int RIGHE = 5;
    private static final int COLONNE = 5;

    public static void main(String[] args) {
        Personaggio eroe = new Personaggio("Cavaliere", 100, 15, 2, 0, 0);

        Equipaggiamento[][] oggetti = new Equipaggiamento[RIGHE][COLONNE];
        oggetti[0][2] = new Equipaggiamento("Spada d'Acciaio", "ARMA", 10);
        oggetti[2][1] = new Equipaggiamento("Scudo di Legno", "SCUDO", 5);

        Personaggio[][] mostri = new Personaggio[RIGHE][COLONNE];
        mostri[1][3] = new Personaggio("Goblin", 45, 12, 1, 1, 3);
        mostri[4][4] = new Personaggio("Drago", 110, 20, 4, 4, 4);
        int mostriRimasti = 2;

        System.out.println("=== BENVENUTO NEL DUNGEON ===");
        System.out.println("Legenda: P = Eroe, E = Equipaggiamento, M = Mostro, . = Vuoto");
        System.out.println("Sconfiggi tutti i mostri esplorando la mappa (W/A/S/D per muoverti, Q per uscire).\n");

        Scanner scanner = new Scanner(System.in);

        while (eroe.isVivo() && mostriRimasti > 0) {
            stampaMappa(eroe, oggetti, mostri);
            System.out.println(eroe);
            System.out.print("Mossa (W/A/S/D/Q): ");

            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.isEmpty()) {
                continue;
            }
            char comando = input.charAt(0);
            if (comando == 'Q') {
                System.out.println("Uscita dal dungeon.");
                break;
            }

            int nuovaRiga = eroe.getRiga();
            int nuovaColonna = eroe.getColonna();

            switch (comando) {
                case 'W':
                    nuovaRiga--;
                    break;
                case 'S':
                    nuovaRiga++;
                    break;
                case 'A':
                    nuovaColonna--;
                    break;
                case 'D':
                    nuovaColonna++;
                    break;
                default:
                    System.out.println("Comando non valido. Usa W, A, S, D o Q.\n");
                    continue;
            }

            if (nuovaRiga < 0 || nuovaRiga >= RIGHE || nuovaColonna < 0 || nuovaColonna >= COLONNE) {
                System.out.println("C'e' un muro! Non puoi andare oltre il bordo della mappa.\n");
                continue;
            }

            eroe.setPosizione(nuovaRiga, nuovaColonna);

            // Controlla se nella nuova cella e' presente un equipaggiamento a terra
            if (oggetti[nuovaRiga][nuovaColonna] != null) {
                Equipaggiamento trovato = oggetti[nuovaRiga][nuovaColonna];
                System.out.println(">> Hai trovato e equipaggiato: " + trovato);
                eroe.equipaggia(trovato);
                oggetti[nuovaRiga][nuovaColonna] = null;
            }

            // Controlla se nella nuova cella e' presente un mostro e avvia il combattimento
            if (mostri[nuovaRiga][nuovaColonna] != null) {
                Personaggio mostro = mostri[nuovaRiga][nuovaColonna];
                System.out.println(">> Incontro con " + mostro.getNome() + "! Inizia il combattimento!");
                combatti(eroe, mostro);

                if (eroe.isVivo()) {
                    System.out.println(">> Hai sconfitto " + mostro.getNome() + "! Sali di livello!");
                    eroe.salitaDiLivello();
                    mostri[nuovaRiga][nuovaColonna] = null;
                    mostriRimasti--;
                }
            }
            System.out.println();
        }

        if (!eroe.isVivo()) {
            System.out.println("=== GAME OVER: " + eroe.getNome() + " e' stato sconfitto! ===");
        } else if (mostriRimasti == 0) {
            System.out.println("=== VITTORIA! Hai ripulito l'intero dungeon! ===");
            System.out.println("Stato finale: " + eroe);
        }

        scanner.close();
    }

    private static void stampaMappa(Personaggio eroe, Equipaggiamento[][] oggetti, Personaggio[][] mostri) {
        for (int r = 0; r < RIGHE; r++) {
            for (int c = 0; c < COLONNE; c++) {
                if (eroe.getRiga() == r && eroe.getColonna() == c) {
                    System.out.print("P ");
                } else if (mostri[r][c] != null) {
                    System.out.print("M ");
                } else if (oggetti[r][c] != null) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    // Risolve un combattimento a turni fino alla sconfitta di uno dei due contendenti
    private static void combatti(Personaggio eroe, Personaggio mostro) {
        int turno = 1;
        while (eroe.isVivo() && mostro.isVivo()) {
            eroe.attacca(mostro);
            if (mostro.isVivo()) {
                mostro.attacca(eroe);
            }
            System.out.println("  Turno " + turno + " | " + eroe.getNome() + " HP: " + eroe.getPuntiVita()
                    + " | " + mostro.getNome() + " HP: " + mostro.getPuntiVita());
            turno++;
        }
    }
}
