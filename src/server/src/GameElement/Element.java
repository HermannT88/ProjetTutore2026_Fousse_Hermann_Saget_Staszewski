package GameElement;

import javafx.scene.paint.Color;
import javafx.scene.image.Image;

/**
 * Classe abstraite qui servira de classe mère aux objets créés par l'utilisateur.
 */
public abstract class Element implements Comparable<Element> {

    /** Hauteur sur la grille (indice plus haut = objet affiché au-dessus des autres). */
    private int zIndex;

    /** Couleur de fond de l'élément. */
    private Color color;

    /** Image de texture de l'élément (s'affiche par-dessus la couleur de fond). */
    private Image image;

    /**
     * Constructeur avec une couleur
     *
     * @param col Couleur de fond
     * @param gridH Hauteur de l'élément
     */
    public Element(int zIndex, Color col ) {
        this.color = col;
        this.zIndex = zIndex;
    }

    /**
     * Constructeur avec une image
     *
     * @param img Couleur de fond
     * @param gridH Hauteur de l'élément
     */
    public Element( int zIndex, Image img) {
        this.image = img;
        this.zIndex = zIndex;
    }

    /**
     * Constructeur avec une couleur et image
     *
     * @param col Couleur de fond
     * @param img Couleur de fond
     * @param zIndex Indice d'affichage de l'élément
     */
    public Element(int zIndex, Color col, Image img) {
        this.zIndex = zIndex;
        this.color = col;
        this.image = img;
    }

    /**
     * Retourne l'image de texture de l'élément.
     *
     * @return L'image de texture.
     */
    public Image getImage() {
        return image;
    }

    /**
     * Définit l'image de texture de l'élément.
     *
     * @param image L'image de texture à appliquer.
     */
    public void setImage(Image image) {
        this.image = image;
    }

    /**
     * Retourne la couleur de fond de l'élément.
     *
     * @return La couleur de fond.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Définit la couleur de fond de l'élément.
     *
     * @param color La couleur de fond à appliquer.
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Retourne la hauteur de l'élément sur la grille.
     *
     * @return La hauteur sur la grille.
     */
    public int getZIndex() {
        return zIndex;
    }

    /**
     * Définit la hauteur de l'élément sur la grille.
     *
     * @param gridHeight La hauteur sur la grille à appliquer.
     */
    public void setZIndex(int zIndex) {
        this.zIndex = zIndex;
    }

    @Override
    public int compareTo(Element other) {
        return Integer.compare(this.zIndex, other.zIndex);
    }
}