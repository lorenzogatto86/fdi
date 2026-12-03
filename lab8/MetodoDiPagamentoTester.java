// Tester polimorfico per la gerarchia MetodoDiPagamento
public class MetodoDiPagamentoTester {
    public static void main(String[] args) {
        MetodoDiPagamento[] pagamenti = {
            new CartaDiCredito(89.90, "EUR", "4532-1198-7654-1234", "Mario Rossi"),
            new PayPal(45.50, "EUR", "mario.rossi@gmail.com"),
            new Bonifico(1250.00, "EUR", "IT60X0542811101000000123456", "Saldo fattura n. 42")
        };

        for (MetodoDiPagamento pagamento : pagamenti) {
            pagamento.elaboraPagamento();
            pagamento.stampaRicevuta();
            System.out.println();
        }
    }
}
