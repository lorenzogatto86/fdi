import java.util.Arrays;

/**
 * Rappresenta il profilo DNA di un indagato nel database investigativo,
 * associando il nome della persona ai conteggi delle ripetizioni consecutive
 * di ciascuna STR analizzata.
 */
public class Profilo {
    private String nome;
    private int[] conteggiSTR;

    /**
     * Costruttore: memorizza il nome e una copia dei conteggi STR.
     */
    public Profilo(String nome, int[] conteggiSTR) {
        this.nome = nome;
        this.conteggiSTR = Arrays.copyOf(conteggiSTR, conteggiSTR.length);
    }

    /**
     * Restituisce il nome dell'indagato.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Restituisce una copia dell'array dei conteggi STR del profilo.
     */
    public int[] getConteggiSTR() {
        return Arrays.copyOf(conteggiSTR, conteggiSTR.length);
    }

    /**
     * Verifica se i conteggi STR di questo profilo coincidono esattamente
     * con quelli rilevati nel campione di DNA da identificare.
     */
    public boolean matches(int[] conteggiCampione) {
        return Arrays.equals(this.conteggiSTR, conteggiCampione);
    }

    /**
     * Due profili sono considerati uguali se hanno gli stessi conteggi STR
     * e lo stesso nome.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profilo)) {
            return false;
        }
        Profilo other = (Profilo) obj;
        return nome.equals(other.nome) && Arrays.equals(this.conteggiSTR, other.conteggiSTR);
    }

    /**
     * Restituisce una descrizione leggibile del profilo (nome + conteggi STR).
     */
    @Override
    public String toString() {
        return nome + " " + Arrays.toString(conteggiSTR);
    }
}
