// Tester per l'esercizio sull'ereditarieta' (Animale, Cane, Gatto)
public class AnimaliTester {
    public static void main(String[] args) {
        Cane fido = new Cane("Fido", 4, "Labrador");
        Gatto micio = new Gatto("Micio", 2, "Tigrato");
        Animale generico = new Animale("Poldo", 5);

        // Uso polimorfico: l'array e' di tipo Animale ma chiama il faiVerso() della sottoclasse reale
        Animale[] animali = { fido, micio, generico };

        System.out.println("=== TEST POLIMORFISMO ===");
        for (Animale a : animali) {
            System.out.println(a);
            a.faiVerso();
            a.dormi();
            System.out.println();
        }

        System.out.println("=== METODI SPECIFICI DELLE SOTTOCLASSI ===");
        fido.scodinzola();
        micio.faiLeFusa();
    }
}
