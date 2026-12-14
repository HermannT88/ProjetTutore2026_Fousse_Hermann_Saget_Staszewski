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
     * Instancie de la grille (patron Singleton).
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
     * Initialise de la grille (patron Singleton).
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
     * Récupére une instance si la grille est déjà initialisée (patron Singleton).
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
     * Ajoute un élément à la grille
     *
     * @param x Coordonnée x de l'élément
     * @param y Coordonnée y de l'élément
     * @param elt Element à ajouter
     */
    public void addElement(int x, int y, Element elt) {
        Coordinate coordinates = new Coordinate(x, y);
        if (!elements.containsKey(coordinates)) {
            elements.put(coordinates, new ArrayList<>());
        }
        elements.get(coordinates).add(elt);
    }

    /**
     * Retire un élément à la grille
     *
     * @param x Coordonnée x de l'élément
     * @param y Coordonnée y de l'élément
     * @param elt Element à retirer
     */
    public void removeElement(int x, int y, Element elt) {
        elements.get(new Coordinate(x, y)).remove(elt);
    }

    /**
     * Renvoi la liste des éléments aux coordonnées x y dans la grille
     *
     * @param x Coordonnée x de la liste
     * @param y Coordonnée y de la liste
     * @return Liste des éléments au coordonnées x y
     */
    public ArrayList<Element> getElementsList(int x, int y) {
        return  elements.get(new Coordinate(x, y));
    }

    /**
     * Bouge un élément d'un endroit à un autre de la grille
     *
     * @param fromX Coordonnée x de départ
     * @param fromY Coordonnée y de départ
     * @param toX Coordonnée x d'arrivée
     * @param toY Coordonnée y d'arrivée
     * @param elt Element à bouger
     */
    public void moveElement (int fromX, int fromY, int toX, int toY, Element elt ) {
        addElement(toX, toY, elt);
        removeElement(fromX, fromY, elt);
    }


}