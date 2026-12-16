package GameElement;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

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

    /** Matrice contenant les couleurs de fond. */
    private final Color[][] backgroundColor;

    /** Matrice contenant les images de fond. */
    private final Image[][] backgroundImage;

    /*** Liste des éléments de la grille avec leurs coordonnées.*/
    private final HashMap<Coordinate, ArrayList<Element>> elements;

    /** Liste de tous les éléments actuellement présents sur la grille. */
    private final ArrayList<Element> allElements;

    // === Patron Singleton ===

    /**
     * Instance de la grille.
     */
    private static Grid instance;

    /**
     * Constructeur privé.
     *
     * @param height   Hauteur de la grille.
     * @param width    Largeur de la grille.
     * @param cellSize Taille des cellules à l'affichage.
     */
    private Grid(int height, int width, double cellSize) {
        this.height = height;
        this.width = width;
        this.cellSize = cellSize;
        this.elements = new HashMap<>();
        this.allElements = new ArrayList<>();
        this.backgroundColor = new Color[width][height];
        this.backgroundImage = new Image[width][height];
    }

    /**
     * Initialise la grille.
     *
     * @param height   Hauteur de la grille.
     * @param width    Largeur de la grille.
     * @param cellSize Taille des cellules à l'affichage.
     * @throws IllegalStateException    Si la grille a déjà été initialisée.
     * @throws IllegalArgumentException Si l'une des dimensions est inférieure ou égale à 0.
     */
    public static synchronized void init(int height, int width, double cellSize) {
        if (instance != null) {
            throw new IllegalStateException("Grid a déjà été initialisée.");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("La hauteur de la grille doit être supérieure à 0");
        }
        if (width <= 0) {
            throw new IllegalArgumentException("La largeur de la grille doit être supérieure à 0");
        }
        if (cellSize <= 0 || !Double.isFinite(cellSize)) { // Condition pour prendre en compte NaN et +Infini
            throw new IllegalArgumentException("La taille des cellules doit être supérieure à 0");
        }
        instance = new Grid(height, width, cellSize);
    }

    /**
     * Récupère une instance si la grille est déjà initialisée.
     *
     * @return L'instance unique de Grid.
     * @throws IllegalStateException Si la grille n'a pas été initialisée.
     */
    public static synchronized Grid getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Grid n'a pas été initialisée.");
        }
        return instance;
    }

    /**
     * Reinitialise l'instance de Grid
     */
    public static synchronized void reset() {
        instance = null;
    }

    // === Modification d'élément dans la grille ===

    /**
     * Ajoute un élément à la grille
     *
     * @param x Coordonnée x de l'élément
     * @param y Coordonnée y de l'élément
     * @param elt Élément à ajouter
     */
    public void addElement(int x, int y, Element elt) {
        checkCoordinates(x, y);
        checkElementNull(elt);
        checkElementNotOnGrid(elt);

        Coordinate coordinates = new Coordinate(x, y);
        if (!elements.containsKey(coordinates)) {
            elements.put(coordinates, new ArrayList<>());
        }
        elements.get(coordinates).add(elt);
        allElements.add(elt);
    }

    /**
     * Retire un élément de la grille
     *
     * @param x Coordonnée x de l'élément
     * @param y Coordonnée y de l'élément
     * @param elt Élément à retirer
     */
    public void removeElement(int x, int y, Element elt) {
        checkCoordinates(x, y);
        checkElementAt(x, y, elt);

        Coordinate coordinates = new Coordinate(x, y);

        // Supprimes toutes les instances à une même coordonnées
        elements.get(coordinates).removeIf(e -> e == elt);
        // Supprime de la liste globale des éléments
        allElements.removeIf(e -> e == elt);

        // Si il n'y a plus d'element aux coordonnées, on supprime l'entrée
        if (elements.get(coordinates).isEmpty()) elements.remove(coordinates);
    }

    /**
     * Renvoie la liste des éléments aux coordonnées x y dans la grille
     *
     * @param x Coordonnée x de la liste
     * @param y Coordonnée y de la liste
     * @return Liste des éléments aux coordonnées x y
     */
    public ArrayList<Element> getElementsList(int x, int y) {
        checkCoordinates(x, y);
        Coordinate coordinates = new Coordinate(x, y);
        ArrayList<Element> listElt = elements.get(coordinates);

        //Si il n'y avait pas d'array list, on renvoi un liste vide
        if (listElt == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(listElt); // Renvoie une nouvelle liste pour empêcher les effets de bord
    }

    /**
     * Bouge un élément d'un endroit à un autre de la grille
     *
     * @param fromX Coordonnée x de départ
     * @param fromY Coordonnée y de départ
     * @param toX Coordonnée x d'arrivée
     * @param toY Coordonnée y d'arrivée
     * @param elt Élément à bouger
     */
    public void moveElement(int fromX, int fromY, int toX, int toY, Element elt) {
        checkCoordinates(fromX, fromY);
        checkElementAt(fromX, fromY, elt);

        checkCoordinates(toX, toY);

        // Si on déplace a la mêmme position, pas besoin de modifier
        if (fromX == toX && fromY == toY) {
            return;
        }

        removeElement(fromX, fromY, elt);
        addElement(toX, toY, elt);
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
        checkCoordinates(x, y);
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
        checkCoordinates(x, y);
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
        checkCoordinates(x1, y1);
        checkCoordinates(x2, y2);

        if ((y1 > y2) || (x1 > x2)) {
            throw new IllegalArgumentException("x1 et y1 ne peuvent pas être plus grand que x2 et y2");
        }

        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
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
    public void fillImageBackground(int x1, int y1, int x2, int y2, Image image) {
        checkCoordinates(x1, y1);
        checkCoordinates(x2, y2);

        if ((y1 > y2) || (x1 > x2)) {
            throw new IllegalArgumentException("x1 et y1 ne peuvent pas être plus grand que x2 et y2");
        }

        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
                this.backgroundImage[i][j] = image;
            }
        }
    }

    /**
     * Retourne la couleur de fond d'une case.
     *
     * @param x Coordonnée x de la case
     * @param y Coordonnée y de la case
     * @return Couleur de fond de la case
     */
    public Color getBackgroundColor(int x, int y) {
        checkCoordinates(x, y);
        return backgroundColor[x][y];
    }

    /**
     * Retourne l'image de fond d'une case.
     *
     * @param x Coordonnée x de la case
     * @param y Coordonnée y de la case
     * @return Image de fond de la case
     */
    public Image getBackgroundImage(int x, int y) {
        checkCoordinates(x, y);
        return backgroundImage[x][y];
    }

    // === Autres Guetter ===

    /**
     * Retourne la hauteur de la grille.
     *
     * @return Hauteur de la grille
     */
    public int getHeight() {
        return height;
    }

    /**
     * Retourne la largeur de la grille.
     *
     * @return Largeur de la grille
     */
    public int getWidth() {
        return width;
    }

    /**
     * Retourne la taille des cellules à l'affichage.
     *
     * @return Taille des cellules
     */
    public double getCellSize() {
        return cellSize;
    }

    // === Methode de vérification ===

    /**
     * Vérifie si un élément est bien présent aux coordonnées x y
     *
     * @param x Coordonnée x de l'élément
     * @param y Coordonnée y de l'élément
     * @param elt Élément dont il faut vérifier l'existence
     * @return si l'élément est présent aux coordonnées
     */
    private boolean isAtCoordinates(int x, int y, Element elt) {
        Coordinate coordinates = new Coordinate(x, y);
        // On vérifie d'abord si la clef est présente (si non l'élement ne peux pas être à ces coordonnées)
        if (elements.containsKey(coordinates)) {
            for (Element e : elements.get(coordinates)) {
                if (e == elt) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Vérifie qu'un élément est présent aux coordonnées indiquées.
     *
     * @param x Coordonnée x de la case
     * @param y Coordonnée y de la case
     * @param elt Élément dont il faut vérifier la présence
     * @throws IllegalArgumentException Si l'élément n'est pas présent aux coordonnées indiquées
     */
    private void checkElementAt(int x, int y, Element elt) {
        if (!isAtCoordinates(x, y, elt)) {
            throw new IllegalArgumentException("L'élément n'est pas présent aux coordonnées : (" + x + ", " + y + ")");
        }
    }

    /**
     * Vérifie que les coordonnées se situent dans les limites de la grille.
     *
     * @param x Coordonnée x à vérifier
     * @param y Coordonnée y à vérifier
     * @throws IllegalArgumentException Si les coordonnées sont en dehors de la grille
     */
    private void checkCoordinates(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IllegalArgumentException("Coordonnées en dehors de la grille : (" + x + ", " + y + ")");
        }
    }

    /**
     * Vérifie que l'élément n'est pas null.
     *
     * @param elt Élément à vérifier
     * @throws NullPointerException Si l'élément est null
     */
    private void checkElementNull(Element elt) {
        if (elt == null) {
            throw new NullPointerException("L'élément est null");
        }
    }

    /**
     * Vérifie que l'élément n'est pas déjà présent sur la grille.
     *
     * @param elt Élément à vérifier
     * @throws IllegalArgumentException Si l'élément est déjà présent sur la grille
     */
    private void checkElementNotOnGrid(Element elt) {
        for (Element e : allElements) {
            if (e == elt) {
                throw new IllegalArgumentException("L'élément est déjà présent sur la grille.");
            }
        }
    }
}