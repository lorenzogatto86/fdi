import java.util.Arrays;
import java.util.Random;

/**
 * Rappresenta un giocatore di Risiko con il proprio nome,
 * i risultati dei tre lanci di dado del turno corrente e il punteggio.
 */
public class Player {
    private static final int NUM_DICE = 3;
    // Un'unica istanza condivisa di Random evita che chiamate ravvicinate
    // (nello stesso millisecondo) generino sequenze identiche.
    private static final Random RANDOM = new Random();

    private String name;
    private int[] dice;
    private int score;

    /**
     * Costruttore: inizializza il giocatore con il nome dato,
     * punteggio a 0 e i tre dadi a 0.
     */
    public Player(String aName) {
        this.name = aName;
        this.dice = new int[NUM_DICE]; // In Java gli elementi int sono inizializzati automaticamente a 0
        this.score = 0;
    }

    /**
     * Restituisce il nome del giocatore.
     */
    public String getName() {
        return name;
    }

    /**
     * Restituisce il punteggio attuale del giocatore.
     * Nota: nella consegna il tipo di ritorno e' indicato come String,
     * ma int permette il confronto diretto dei punteggi (e la concatenazione in stampa).
     */
    public int getScore() {
        return score;
    }

    /**
     * Simula un turno lanciando tre dadi: assegna a ciascun elemento
     * un numero pseudo-casuale intero compreso tra 1 e 6.
     */
    public void turno() {
        for (int i = 0; i < dice.length; i++) {
            // nextInt(6) restituisce un valore in [0, 5]; aggiungendo 1 otteniamo [1, 6]
            dice[i] = RANDOM.nextInt(6) + 1;
        }
    }

    /**
     * Restituisce un NUOVO array contenente i valori dei lanci ordinati
     * in ordine crescente, senza modificare l'ordine originale in this.dice.
     */
    public int[] sortDice() {
        // Copia difensiva per non alterare l'array interno dei lanci originali
        int[] sorted = new int[dice.length];
        for (int i = 0; i < dice.length; i++) {
            sorted[i] = dice[i];
        }
        Arrays.sort(sorted);
        return sorted;
    }

    /**
     * Incrementa il punteggio del giocatore di 1.
     */
    public void addPoint() {
        score++;
    }

    /**
     * Riporta il punteggio del giocatore a 0.
     */
    public void resetScore() {
        score = 0;
    }

    /**
     * Restituisce la rappresentazione testuale del giocatore
     * con i valori ottenuti nei tre lanci.
     */
    @Override
    public String toString() {
        return "lanci di " + name + ": " + dice[0] + " " + dice[1] + " " + dice[2];
    }
}
