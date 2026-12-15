package GameElement;

import javafx.scene.paint.Color;
import javafx.scene.image.Image;

/**
 * Classe abstraite qui servira de classe mère aux objets créés par l'utilisateur.
 */
public abstract class Element {

    /** Hauteur sur la grille (indice plus haut = objet affiché au-dessus des autres). */
    private int gridHeight;

    /** Couleur de fond de l'élément. */
    private Color color;

    /** Image de texture de l'élément (s'affiche par-dessus la couleur de fond). */
    private Image image;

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
    public int getGridHeight() {
        return gridHeight;
    }

    /**
     * Définit la hauteur de l'élément sur la grille.
     *
     * @param gridHeight La hauteur sur la grille à appliquer.
     */
    public void setGridHeight(int gridHeight) {
        this.gridHeight = gridHeight;
    }
}