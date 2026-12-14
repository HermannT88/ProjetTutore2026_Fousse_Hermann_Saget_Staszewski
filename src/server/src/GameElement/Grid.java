package GameElement;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Représente la grille sur laquelle va se dérouler le jeu
 */
public class Grid {

    /** Hauteur de la grille. */
    private final int height;

    /** Largeur de la grille. */
    private final int width;

    /**
     * Instance de la grille (patron Singleton).
     */
    private static Grid instance;

    /**
     * Liste des éléments de la grille avec leurs coordonnées.
     */
    private final HashMap<Coordinate, ArrayList<Element>> elements;


    /**
     * Constructeur privé (patron Singleton).
     *
     * @param height Hauteur de la grille.
     * @param width  Largeur de la grille.
     */
    private Grid(int height, int width) {
        this.height = height;
        this.width = width;
        this.elements = new HashMap<>();
    }

    /**
     * Initialisation de la grille (patron Singleton).
     *
     * @param height Hauteur de la grille.
     * @param width  Largeur de la grille.
     */
    public static synchronized void init(int height, int width) {
        if (instance == null) {
            instance = new Grid(height, width);
        }
    }

    /**
     * Récupérer une instance si la grille est déjà initialisée (patron Singleton).
     *
     * @return L'instance unique de Grid}.
     * @throws IllegalStateException Si la grille n'a pas été initialisée.
     */
    public static synchronized Grid getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Grid n'a pas été initialisée.");
        }
        return instance;
    }

    /**
     * Ajoute un élément à {@code elements} aux coordonnées x y
     *
     * @param x Coordonnée x de l'élément
     * @param y Coordonnée y de l'élément
     * @param elt Element à ajouter
     */
    public void addElement(int x, int y, Element elt) {
        Coordinate coordinate = new Coordinate(x, y);
        if (!elements.containsKey(coordinate)) {
            elements.put(coordinate, new ArrayList<>());
        }
        elements.get(coordinate).add(elt);
    }

}