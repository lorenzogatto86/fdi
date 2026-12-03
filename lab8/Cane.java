public class Cane extends Animale {
    private String razza;

    public Cane(String nome, int eta, String razza) {
        super(nome, eta);
        this.razza = razza;
    }

    public String getRazza() {
        return razza;
    }

    @Override
    public void faiVerso() {
        System.out.println(nome + " abbaia: Bau! Bau!");
    }

    public void scodinzola() {
        System.out.println(nome + " scodinzola felice.");
    }

    @Override
    public String toString() {
        return "Cane " + super.toString() + " - Razza: " + razza;
    }
}
