package GameElement;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Représente la grille sur laquelle va se dérouler le jeu
 */
public class Grid {

    // === Attributs ===

    /** Hauteur de la grille. */
    private final int height;

    /** Largeur de la grille. */
    private final int width;

    /** Taille des cellules à l'affichage. */
    private final double cellSize;

    /** Matrice contenant les couleurs de fonds. */
    private Color[][] backgroundColor;

    /** Matrice contenant les images de fonds. */
    private Image[][] backgroundImage;

    /**
     * Liste des éléments de la grille avec leurs coordonnées.
     */
    private final HashMap<Coordinate, ArrayList<Element>> elements;

    // === Patron Singleton ===

    /**
     * Instancie de la grille.
     */
    private static Grid instance;

    /**
     * Constructeur privé.
     *
     * @param height Hauteur de la grille.
     * @param width  Largeur de la grille.
     */
    private Grid(int height, int width, double cellSize) {
        this.height = height;
        this.width = width;
        this.cellSize = cellSize;
        this.elements = new HashMap<>();
        this.backgroundColor = new Color[height][width];
        this.backgroundImage = new Image[height][width];
    }

    /**
     * Initialise de la grille.
     *
     * @param height Hauteur de la grille.
     * @param width  Largeur de la grille.
     */
    public static synchronized void init(int height, int width, double cellSize) {
        if (instance == null) {
            instance = new Grid(height, width, cellSize);
        }
    }

    /**
     * Récupére une instance si la grille est déjà initialisée.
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

    // === Modification d'élément dans la gille ===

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
        Coordinate coordinates = new Coordinate(x, y);
        if(elements.containsKey(coordinates)){
        return elements.get(coordinates);
        }
        throw new NullPointerException("Aucun élément n'est présent aux coordonnées : "+ x +", " + y);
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
        if (isAtCoordinates(fromX, fromY, elt)) {
            addElement(toX, toY, elt);
            removeElement(fromX, fromY, elt);
        } else {
            throw new NullPointerException("L'élément n'est pas présent aux coordonnées : "+ toX +", " + toY);
        }
    }

    /**
     * Vérifie si une élement est bien présent aux coordonnées x y
     *
     * @param x Coordonnée x de l'élément
     * @param y Coordonnée y de l'élément
     * @param elt Element dont il faut verifier l'existance
     * @return si l'élément est présent aux coordonnées
     */
    private boolean isAtCoordinates (int x, int y,  Element elt) {
        // On vérifie d'abord si la clef est présente (si non l'élement ne peux pas être à ces coordonnées)
        if(elements.containsKey(new Coordinate(x, y))){
            // Si la clef est présente on regarde si oui ou non le tableau aux coordonnées contient l'élement
            //(On ne peux pas verifier en une fois car si la clef n'existe pas, null.contains(elt) renvoi une exception)
            return elements.get(new Coordinate(x, y)).contains(elt);
        }
        return false;
    }

    // === Gestion du fond ===

    /**
     * Applique une couleur de fond à des coordonnées
     *
     * @param x Coordonnée x de la case
     * @param y Coordonnée y de la case
     * @param color Couleur à appliquer sur la case
     */
    public void setColorBackground(int x, int y, Color color) {
        this.backgroundColor[x][y] = color;
    }

    /**
     * Applique une image de fond à des coordonnées
     *
     * @param x Coordonnée x de la case
     * @param y Coordonnée y de la case
     * @param image Image à appliquer sur la case
     */
    public void setImageBackground(int x, int y, Image image) {
        this.backgroundImage[x][y] = image;
    }

    /**
     * Applique une couleur de fond sur une zone
     *
     * @param x1 Coordonnée x du premier point
     * @param y1 Coordonnée y du premier point
     * @param x2 Coordonnée x du second point
     * @param y2 Coordonnée y du second point
     * @param color Couleur à appliquer sur la case
     */
    public void fillColorBackground(int x1, int y1, int x2, int y2, Color color) {
        for(int i = x1; i < x2; i++){
            for(int j = y1; j < y2; j++){
                this.backgroundColor[i][j] = color;
            }
        }
    }

    /**
     * Applique une image de fond sur une zone
     *
     * @param x1 Coordonnée x du premier point
     * @param y1 Coordonnée y du premier point
     * @param x2 Coordonnée x du second point
     * @param y2 Coordonnée y du second point
     * @param image Image à appliquer sur la case
     */
    public void fillImageBackground(int x1, int y1, int x2, int y2,  Image image) {
        for(int i = x1; i < x2; i++){
            for(int j = y1; j < y2; j++){
                this.backgroundImage[i][j] = image;
            }
        }
    }
}