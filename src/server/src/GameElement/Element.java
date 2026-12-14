package GameElement;

import java.awt.*;

/**
 * Class abstraite qui serviera de class mère aux objets créé par l'utilisateur
 */
public abstract class Element {

    /** Hauteur sur la grille */
    private int gridHeight; // Indice plus haut = Objet afficher au-dessus des autres
    /** Couleur de fond de l'élément */
    private Color color;
    /** Image de texture de l'élément (s'affiche par dessus la couleur de fond) */
    private Image image;



    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public int getGridHeight() {
        return gridHeight;
    }

    public void setGridHeight(int gridHeight) {
        this.gridHeight = gridHeight;
    }
}
