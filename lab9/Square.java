import java.awt.Rectangle;

/**
 * Esercizio 3 - Ereditarieta', sovrascrittura di metodi e polimorfismo.
 * Modella un quadrato estendendo java.awt.Rectangle.
 *
 * Risposta alla domanda nei suggerimenti:
 * Square NON necessita di alcun nuovo campo di esemplare rispetto a Rectangle,
 * perche' utilizza i campi ereditati (x, y, width, height) mantenendo l'invariante
 * width == height. Di conseguenza:
 * - NON e' necessario sovrascrivere equals(Object): quello di Rectangle confronta
 *   gia' x, y, width e height.
 * - NON e' necessario sovrascrivere toString(): quello di Rectangle usa
 *   getClass().getName(), stampando automaticamente "Square[x=...,y=...,width=...,height=...]".
 */
public class Square extends Rectangle {

    private static final long serialVersionUID = 1L;

    /**
     * Costruisce un quadrato specificando le coordinate del centro e la lunghezza del lato.
     * Poiche' Rectangle memorizza l'angolo in alto a sinistra (x, y) tramite interi,
     * il posizionamento del centro puo' avere un'approssimazione di +-1 per lati dispari.
     *
     * @param centerX coordinata x del centro del quadrato
     * @param centerY coordinata y del centro del quadrato
     * @param side    lunghezza del lato del quadrato (deve essere >= 0)
     * @throws IllegalArgumentException se il lato e' negativo
     */
    public Square(int centerX, int centerY, int side) {
        // Invoca il costruttore di Rectangle calcolando l'angolo in alto a sinistra dal centro
        super(centerX - side / 2, centerY - side / 2, side, side);
        if (side < 0) {
            throw new IllegalArgumentException("La dimensione del lato non puo' essere negativa: " + side);
        }
    }

    /**
     * Calcola e restituisce l'area del quadrato.
     *
     * @return area del quadrato (width * height)
     */
    public int getArea() {
        return width * height;
    }

    /**
     * Sovrascrive setSize(int, int) di Rectangle per preservare l'invariante di quadrato.
     * Ridimensiona il quadrato solo se width == height (e non negativi); altrimenti
     * lancia IllegalArgumentException.
     *
     * @param width  nuova larghezza
     * @param height nuova altezza
     * @throws IllegalArgumentException se width != height oppure se sono negativi
     */
    @Override
    public void setSize(int width, int height) {
        if (width != height) {
            throw new IllegalArgumentException(
                    "Un quadrato deve avere larghezza e altezza uguali (ricevuto: width="
                            + width + ", height=" + height + ").");
        }
        if (width < 0) {
            throw new IllegalArgumentException(
                    "La dimensione del quadrato non puo' essere negativa: " + width);
        }
        // Invoca la versione della superclasse Rectangle per aggiornare width e height
        super.setSize(width, height);
    }

    /**
     * Overload di setSize: ridimensiona il quadrato usando una singola dimensione.
     *
     * @param dim nuova lunghezza del lato
     * @throws IllegalArgumentException se dim e' negativo
     */
    public void setSize(int dim) {
        setSize(dim, dim);
    }
}
