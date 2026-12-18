import javax.swing.JFrame;

/**
 * Classe eseguibile che apre la finestra ("tavolozza") per visualizzare
 * il quadro generato ricorsivamente in stile Mondrian da BlockComponent.
 */
public class MondrianViewer {

    public static void main(String[] args) {
        JFrame frame = new JFrame();

        final int FRAME_WIDTH = 800;
        final int FRAME_HEIGHT = 800;

        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setTitle("Art Attack - Mondrian");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BlockComponent component = new BlockComponent();
        frame.add(component);

        frame.setVisible(true);
    }
}
