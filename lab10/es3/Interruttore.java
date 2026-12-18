/**
 * Rappresenta un interruttore collegato insieme a tutti gli altri oggetti
 * Interruttore a una stessa lampadina condivisa.
 *
 * Concetto chiave:
 * - status e' una variabile d'istanza: ogni interruttore ha il proprio stato (up/down).
 * - bulbOn e' una variabile statica (di classe): esiste una sola copia condivisa
 *   da tutte le istanze di Interruttore, quindi qualsiasi numero di interruttori
 *   (2, 3 o piu') puo' accendere/spegnere la stessa lampadina senza usare logica AND/OR.
 */
public class Interruttore {
    // Variabile statica condivisa da tutti gli oggetti Interruttore: false = spenta, true = accesa
    private static boolean bulbOn = false;

    // Variabile d'istanza propria di ogni singolo interruttore: false = "down", true = "up"
    private boolean status;

    /**
     * Costruttore: inizializza il singolo interruttore in stato "down" (false).
     * La creazione di un nuovo interruttore non altera lo stato della lampadina.
     */
    public Interruttore() {
        this.status = false;
    }

    /**
     * Metodo di accesso allo stato del singolo interruttore.
     *
     * @return true se l'interruttore e' "up", false se e' "down"
     */
    public boolean getStatusInterruttore() {
        return status;
    }

    /**
     * Metodo di accesso alla variabile statica che rappresenta la lampadina condivisa.
     *
     * @return true se la lampadina e' accesa, false se e' spenta
     */
    public boolean isBulbOn() {
        return bulbOn;
    }

    /**
     * Inverte lo stato di questo interruttore (up <-> down)
     * e contemporaneamente inverte lo stato della lampadina condivisa (accesa <-> spenta).
     */
    public void changeStatus() {
        status = !status;
        bulbOn = !bulbOn;
    }

    /**
     * Restituisce una descrizione testuale dello stato dell'interruttore:
     * "up" se status e' true, "down" se status e' false.
     */
    public String printStatus() {
        return status ? "up" : "down";
    }
}
