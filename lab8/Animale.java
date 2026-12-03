// Superclasse base per dimostrare ereditarieta' e polimorfismo
public class Animale {
    protected String nome;
    protected int eta;

    public Animale(String nome, int eta) {
        this.nome = nome;
        this.eta = eta;
    }

    public String getNome() {
        return nome;
    }

    public int getEta() {
        return eta;
    }

    public void faiVerso() {
        System.out.println(nome + " emette un verso generico.");
    }

    public void dormi() {
        System.out.println(nome + " sta dormendo... Zzz");
    }

    @Override
    public String toString() {
        return nome + " (" + eta + " anni)";
    }
}
