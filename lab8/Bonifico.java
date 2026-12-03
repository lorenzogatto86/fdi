public class Bonifico extends MetodoDiPagamento {
    private String iban;
    private String causale;

    public Bonifico(double importo, String valuta, String iban, String causale) {
        super(importo, valuta);
        this.iban = iban;
        this.causale = causale;
    }

    @Override
    public void elaboraPagamento() {
        System.out.println("Disposizione bonifico SEPA verso IBAN: " + iban);
        System.out.println("Causale: " + causale + " (Accredito previsto in 1-2 giorni lavorativi)...");
    }
}
