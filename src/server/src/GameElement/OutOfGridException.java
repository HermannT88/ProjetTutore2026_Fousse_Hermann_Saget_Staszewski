package GameElement;

public class OutOfGridException extends RuntimeException {
    public OutOfGridException(int x, int y) {
        super("Coordonnées en dehors de la grille : (" + x + ", " + y + ")");
    }
}
