public class CartaDiCredito extends MetodoDiPagamento {
    private String numeroCarta;
    private String titolare;

    public CartaDiCredito(double importo, String valuta, String numeroCarta, String titolare) {
        super(importo, valuta);
        this.numeroCarta = numeroCarta;
        this.titolare = titolare;
    }

    // Maschera il numero di carta mostrando solo le ultime 4 cifre
    @Override
    public void elaboraPagamento() {
        String ultimeQuattro = numeroCarta.length() >= 4
                ? numeroCarta.substring(numeroCarta.length() - 4)
                : numeroCarta;
        System.out.println("Elaborazione pagamento con Carta di Credito (**** " + ultimeQuattro + ") di " + titolare + " ...");
    }
}
