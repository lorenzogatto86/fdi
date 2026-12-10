import java.util.Locale;

/**
 * Esercizio 2 - Classe BankAccount che implementa l'interfaccia Comparable.
 * L'ordinamento naturale tra due conti correnti e' definito in base al saldo (balance).
 */
public class BankAccount implements Comparable<BankAccount> {

    private double balance;

    /**
     * Costruisce un conto bancario con saldo iniziale pari a zero.
     */
    public BankAccount() {
        this.balance = 0.0;
    }

    /**
     * Costruisce un conto bancario con un saldo iniziale specificato.
     *
     * @param initialBalance saldo iniziale del conto
     * @throws IllegalArgumentException se il saldo iniziale e' negativo
     */
    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Il saldo iniziale non puo' essere negativo.");
        }
        this.balance = initialBalance;
    }

    /**
     * Deposita una somma di denaro sul conto.
     *
     * @param amount importo da depositare (deve essere positivo)
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("L'importo del deposito deve essere positivo.");
        }
        balance += amount;
    }

    /**
     * Preleva una somma di denaro dal conto.
     *
     * @param amount importo da prelevare (deve essere positivo e non superiore al saldo)
     */
    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Importo di prelievo non valido.");
        }
        balance -= amount;
    }

    /**
     * Restituisce il saldo attuale del conto.
     *
     * @return il saldo corrente
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Confronta questo conto con un altro conto in base al saldo.
     * Nota: evitiamo (int)(this.balance - other.balance) perche' differenze tra 0 e 1
     * verrebbero troncate a 0 generando confronti errati.
     *
     * @param other il conto con cui confrontare questo oggetto
     * @return un intero negativo se this < other, 0 se uguali, positivo se this > other
     */
    @Override
    public int compareTo(BankAccount other) {
        if (other == null) {
            throw new NullPointerException("Impossibile confrontare con un BankAccount null.");
        }
        return Double.compare(this.balance, other.balance);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "BankAccount[saldo=%.2f EUR]", balance);
    }
}
