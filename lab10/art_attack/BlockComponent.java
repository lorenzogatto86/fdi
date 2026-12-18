import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Random;
import javax.swing.JComponent;

/**
 * Componente grafico che genera un'opera astratta in stile Piet Mondrian
 * suddividendo ricorsivamente la tela in rettangoli colorati bordati di nero.
 */
public class BlockComponent extends JComponent {

    /**
     * Metodo invocato automaticamente da Swing per disegnare il componente.
     * Divide casualmente la tela iniziale in 4 regioni (alto-sx, alto-dx,
     * basso-sx, basso-dx) e avvia la ricorsione su ciascuna di esse.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }

        // Bordo nero spesso per richiamare le tipiche linee dei quadri di Mondrian
        g2.setStroke(new BasicStroke(3));

        Random rand = new Random();
        int midX = randomSplit(rand, width);
        int midY = randomSplit(rand, height);

        // Chiamate ricorsive sulle 4 regioni principali della tavolozza:
        // 1. Regione in alto a sinistra
        mondrian(g2, 0, 0, midX, midY);
        // 2. Regione in alto a destra
        mondrian(g2, midX, 0, width - midX, midY);
        // 3. Regione in basso a sinistra
        mondrian(g2, 0, midY, midX, height - midY);
        // 4. Regione in basso a destra
        mondrian(g2, midX, midY, width - midX, height - midY);
    }

    /**
     * Algoritmo ricorsivo di suddivisione in stile Mondrian su una regione
     * rettangolare di origine (x, y), larghezza w e altezza h.
     *
     * Casi gestiti:
     * 1. Caso base (w <= MINw && h <= MINh): la regione e' abbastanza piccola,
     *    quindi viene colorata casualmente (palette Mondrian) con bordo nero.
     * 2. Stop probabilistico: con probabilita' PROBABILITY% una regione grande
     *    non viene ulteriormente divisa e viene lasciata bianca con bordo nero.
     * 3. Caso ricorsivo:
     *    - 3a) solo w e' piccola -> si divide casualmente solo l'altezza (2 regioni);
     *    - 3b) solo h e' piccola -> si divide casualmente solo la larghezza (2 regioni);
     *    - 3c) sia w che h sono grandi -> si dividono entrambe (4 regioni).
     */
    public static void mondrian(Graphics2D g2, int x, int y, int w, int h) {
        // Parametri personalizzabili per sperimentare stili visivi diversi
        final int MINw = 120;
        final int MINh = 120;
        final int PROBABILITY = 10; // Percentuale di arresto anticipato su regioni grandi

        Random rand = new Random();

        // 1) Caso base: regione sufficientemente piccola sia in larghezza che in altezza
        if (w <= MINw && h <= MINh) {
            Color colore = scegliColoreMondrian(rand);
            disegnaRettangolo(g2, x, y, w, h, colore);
            return;
        }

        // 2) Interruzione probabilistica: nel PROBABILITY% dei casi non suddivide
        //    e lascia un rettangolo bianco
        if (rand.nextInt(100) < PROBABILITY) {
            disegnaRettangolo(g2, x, y, w, h, Color.WHITE);
            return;
        }

        // 3) Suddivisione ricorsiva della regione
        if (w <= MINw) {
            // 3a) Solo la larghezza e' piccola: divide l'altezza tra 1/3 e 2/3
            int splitH = randomSplit(rand, h);
            mondrian(g2, x, y, w, splitH);                      // meta' superiore
            mondrian(g2, x, y + splitH, w, h - splitH);         // meta' inferiore
        } else if (h <= MINh) {
            // 3b) Solo l'altezza e' piccola: divide la larghezza tra 1/3 e 2/3
            int splitW = randomSplit(rand, w);
            mondrian(g2, x, y, splitW, h);                      // meta' sinistra
            mondrian(g2, x + splitW, y, w - splitW, h);         // meta' destra
        } else {
            // 3c) Sia larghezza che altezza sono grandi: divide in 4 sotto-regioni
            int splitW = randomSplit(rand, w);
            int splitH = randomSplit(rand, h);
            mondrian(g2, x, y, splitW, splitH);                             // alto-sx
            mondrian(g2, x + splitW, y, w - splitW, splitH);                // alto-dx
            mondrian(g2, x, y + splitH, splitW, h - splitH);                // basso-sx
            mondrian(g2, x + splitW, y + splitH, w - splitW, h - splitH);   // basso-dx
        }
    }

    /**
     * Calcola un punto di taglio casuale compreso tra 1/3 e 2/3 della dimensione data,
     * garantendo che entrambe le parti abbiano dimensione strettamente positiva
     * (condizione necessaria per la terminazione della ricorsione).
     */
    private static int randomSplit(Random rand, int size) {
        int min = size / 3;
        int max = (2 * size) / 3;
        if (min < 1) {
            min = 1;
        }
        if (max <= min) {
            return size / 2;
        }
        return min + rand.nextInt(max - min + 1);
    }

    /**
     * Sceglie un colore tipico di Mondrian (bianco piu' frequente, piu' i tre colori primari).
     */
    private static Color scegliColoreMondrian(Random rand) {
        int choice = rand.nextInt(6);
        switch (choice) {
            case 0:
                return Color.RED;
            case 1:
                return Color.BLUE;
            case 2:
                return Color.YELLOW;
            default:
                // 3, 4, 5 -> bianco (50% di probabilita' per un effetto piu' fedele a Mondrian)
                return Color.WHITE;
        }
    }

    /**
     * Riempie prima il rettangolo con il colore scelto e disegna poi il bordo nero
     * sopra di esso, evitando che il riempimento copra i lati del bordo.
     */
    private static void disegnaRettangolo(Graphics2D g2, int x, int y, int w, int h, Color fill) {
        g2.setColor(fill);
        g2.fillRect(x, y, w, h);
        g2.setColor(Color.BLACK);
        g2.drawRect(x, y, w, h);
    }
}
