public class Gatto extends Animale {
    private String colorePelo;

    public Gatto(String nome, int eta, String colorePelo) {
        super(nome, eta);
        this.colorePelo = colorePelo;
    }

    public String getColorePelo() {
        return colorePelo;
    }

    @Override
    public void faiVerso() {
        System.out.println(nome + " miagola: Miao!");
    }

    public void faiLeFusa() {
        System.out.println(nome + " fa le fusa: Prrr...");
    }

    @Override
    public String toString() {
        return "Gatto " + super.toString() + " - Pelo: " + colorePelo;
    }
}
