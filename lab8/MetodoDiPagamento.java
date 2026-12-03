// Classe astratta che definisce la struttura comune a tutti i metodi di pagamento
public abstract class MetodoDiPagamento {
    protected double importo;
    protected String valuta;

    public MetodoDiPagamento(double importo, String valuta) {
        this.importo = importo;
        this.valuta = valuta;
    }

    // Ogni sottoclasse definira' la propria logica specifica di elaborazione
    public abstract void elaboraPagamento();

    // Comportamento condiviso da tutti i metodi di pagamento
    public void stampaRicevuta() {
        System.out.println("Ricevuta generata: operazione di " + importo + " " + valuta + " registrata");
    }
}
