// Versione estesa di Personaggio con difesa, equipaggiamento e coordinate sulla mappa del dungeon
public class Personaggio {
    private String nome;
    private int puntiVita;
    private int puntiVitaMax;
    private int attacco;
    private int difesa;
    private int livello;
    private int riga;
    private int colonna;

    public Personaggio(String nome, int puntiVitaMax, int attacco, int difesa, int riga, int colonna) {
        this.nome = nome;
        this.puntiVitaMax = puntiVitaMax;
        this.puntiVita = puntiVitaMax;
        this.attacco = attacco;
        this.difesa = difesa;
        this.livello = 1;
        this.riga = riga;
        this.colonna = colonna;
    }

    public Personaggio(String nome, int puntiVitaMax, int attacco) {
        this(nome, puntiVitaMax, attacco, 0, 0, 0);
    }

    public Personaggio(String nome) {
        this(nome, 100, 15, 0, 0, 0);
    }

    public String getNome() {
        return nome;
    }

    public int getPuntiVita() {
        return puntiVita;
    }

    public int getLivello() {
        return livello;
    }

    public int getAttacco() {
        return attacco;
    }

    public int getDifesa() {
        return difesa;
    }

    public int getRiga() {
        return riga;
    }

    public int getColonna() {
        return colonna;
    }

    public void setPosizione(int riga, int colonna) {
        this.riga = riga;
        this.colonna = colonna;
    }

    public boolean isVivo() {
        return puntiVita > 0;
    }

    // Applica il danno ridotto dalla difesa del personaggio, evitando valori negativi
    public void subisciDanno(int danno) {
        if (danno > 0) {
            int dannoEffettivo = Math.max(0, danno - difesa);
            puntiVita = Math.max(0, puntiVita - dannoEffettivo);
        }
    }

    public void cura(int puntiCura) {
        if (isVivo() && puntiCura > 0) {
            puntiVita = Math.min(puntiVitaMax, puntiVita + puntiCura);
        }
    }

    public void attacca(Personaggio bersaglio) {
        if (bersaglio != null && this.isVivo() && bersaglio.isVivo()) {
            bersaglio.subisciDanno(this.attacco);
        }
    }

    // Somma il bonus dell'equipaggiamento all'attacco (ARMA) o alla difesa (SCUDO)
    public void equipaggia(Equipaggiamento e) {
        if (e == null) {
            return;
        }
        if (e.getTipo().equalsIgnoreCase("ARMA")) {
            attacco += e.getBonus();
        } else if (e.getTipo().equalsIgnoreCase("SCUDO")) {
            difesa += e.getBonus();
        }
    }

    public void salitaDiLivello() {
        livello++;
        puntiVitaMax += 20;
        puntiVita = puntiVitaMax;
        attacco += 5;
    }

    @Override
    public String toString() {
        return nome + " [Liv. " + livello + "] - HP: " + puntiVita + "/" + puntiVitaMax
                + " - ATK: " + attacco + " - DEF: " + difesa
                + " - Pos: (" + riga + "," + colonna + ")";
    }
}
