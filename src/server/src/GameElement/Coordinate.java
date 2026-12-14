package GameElement;

/**
 * Représente des coordonnées dans la {@link Grid}
 */
public class Coordinate {

    /** Coordonnée x */
    private int x;
    /** Coordonnée y */
    private int y;

    /**
     * Constructeur, crée des coordonnées x y
     *
     * @param x coordonnée x
     * @param y coordonnée y
     */
    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }
}