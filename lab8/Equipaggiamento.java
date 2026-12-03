// Rappresenta un oggetto equipaggiabile (arma o scudo) trovabile nel dungeon
public class Equipaggiamento {
    private String nome;
    private String tipo; // "ARMA" oppure "SCUDO"
    private int bonus;

    public Equipaggiamento(String nome, String tipo, int bonus) {
        if (tipo == null || (!tipo.equalsIgnoreCase("ARMA") && !tipo.equalsIgnoreCase("SCUDO"))) {
            throw new IllegalArgumentException("Tipo equipaggiamento non valido: usare ARMA o SCUDO.");
        }
        this.nome = nome;
        this.tipo = tipo.toUpperCase();
        this.bonus = Math.max(0, bonus);
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public int getBonus() {
        return bonus;
    }

    @Override
    public String toString() {
        String stat = tipo.equals("ARMA") ? "Attacco" : "Difesa";
        return nome + " [" + tipo + ", +" + bonus + " " + stat + "]";
    }
}
