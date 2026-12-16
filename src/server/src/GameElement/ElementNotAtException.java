package GameElement;

public class ElementNotAtException extends RuntimeException {
    public ElementNotAtException(int x, int y) {
        super("L'élément n'est pas présent aux coordonnées : (" + x + ", " + y + ")");
    }
}