package GameElement;

import java.util.ArrayList;
import java.util.HashMap;

public class Grid {
    // Taille de la grille
    private int height;
    private int width;

    // Instance de la grille (patron Sinlgeton)
    private static Grid instance;

    // Listes des elements de la grille avec leurs coordonnées
    private HashMap<Coordinate, ArrayList<Coordinate>> elements;


    private Grid(int h, int w) {
        this.height = h;
        this.width = w;
    }

    public static synchronized void init(int height, int width) {
        if (instance == null) {
            instance = new Grid(height, width);
        }
    }

    public static synchronized Grid getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Grid n'a pas été initialisée.");
        }
        return instance;
    }
}