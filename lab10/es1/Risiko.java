import java.util.Scanner;

/**
 * Classe eseguibile che simula un turno di Risiko tra due giocatori:
 * acquisisce i nomi, lancia i dadi, ordina i risultati, confronta i tiri
 * e determina il vincitore.
 */
public class Risiko {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Giocatore n. 1? ");
        String nome1 = in.nextLine();
        System.out.print("Giocatore n. 2? ");
        String nome2 = in.nextLine();

        Player p1 = new Player(nome1);
        Player p2 = new Player(nome2);

        // Lancio dei tre dadi per entrambi i giocatori
        p1.turno();
        p2.turno();

        // Stampa implicita tramite toString()
        System.out.println(p1);
        System.out.println(p2);

        // Ordinamento dei lanci in nuovi array e stampa
        System.out.println("lanci ordinati");
        int[] sorted1 = p1.sortDice();
        stampaLanciOrdinati(sorted1, p1.getName());

        int[] sorted2 = p2.sortDice();
        stampaLanciOrdinati(sorted2, p2.getName());

        // Confronto elemento per elemento dei lanci ordinati:
        // in caso di pareggio vince il secondo giocatore (chi difende)
        for (int i = 0; i < sorted1.length; i++) {
            if (sorted1[i] > sorted2[i]) {
                p1.addPoint();
            } else {
                p2.addPoint();
            }
        }

        // Calcolo e stampa del vincitore
        System.out.println(vincitore(p1, p2));

        in.close();
    }

    /**
     * Stampa i valori di un array ordinato seguiti dal nome del giocatore.
     */
    private static void stampaLanciOrdinati(int[] sortedDice, String playerName) {
        for (int i = 0; i < sortedDice.length; i++) {
            System.out.print(sortedDice[i] + " ");
        }
        System.out.println(playerName);
    }

    /**
     * Determina chi ha vinto il turno confrontando i punteggi dei due giocatori.
     * In caso di parita' (non possibile con 3 dadi) favorisce comunque il difensore (p2).
     */
    public static String vincitore(Player p1, Player p2) {
        if (p1.getScore() > p2.getScore()) {
            return p1.getName() + " vince " + p1.getScore() + " a " + p2.getScore();
        } else {
            return p2.getName() + " vince " + p2.getScore() + " a " + p1.getScore();
        }
    }
}
