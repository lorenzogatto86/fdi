public class PayPal extends MetodoDiPagamento {
    private String emailAccount;

    public PayPal(double importo, String valuta, String emailAccount) {
        super(importo, valuta);
        this.emailAccount = emailAccount;
    }

    @Override
    public void elaboraPagamento() {
        System.out.println("Reindirizzamento a PayPal e addebito sull'account: " + emailAccount + " ...");
    }
}
