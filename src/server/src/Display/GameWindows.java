package Display;

import GameElement.Element;
import GameElement.Grid;
import GameElement.TestElementJeton;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Construit et lance la fenêtre d'exécution du jeu.
 */
public class GameWindows extends Application {

    /** Nom du jeu qui s'affiche en haut de la fenêtre. */
    private String gameName;
    /** Grille du jeu qui s'affiche sur la fenêtre. */
    private Grid grid;

    /**
     * Construit le canvas avec la grille du jeu dessus.
     *
     * @param grid Grille du jeu
     * @return Canvas avec la grille du jeu
     */
    private Canvas canvasBuilder(Grid grid) {

        // Calcul de la hauteur et de la largeur du canvas
        double canvaHeight = grid.getHeight() * grid.getCellSize();
        double canvaWidth = grid.getWidth() * grid.getCellSize();

        Canvas canvas = new Canvas(canvaWidth, canvaHeight);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        double cellSize = grid.getCellSize();

        // Parcours de toute la grille
        for (int x = 0; x < grid.getWidth(); x++) {
            for (int y = 0; y < grid.getHeight(); y++) {

                // Dessine le fond des cellules
                drawBackGroundCell(grid, x, y, cellSize, gc);
                // Dessine les élements
                drawElement(grid, x, y, cellSize, gc);
            }
        }
        return canvas;
    }

    /**
     * Sous-méthode permettant de dessiner une case (x, y) d'une grille aux coordonnées (x, y) d'un canvas
     *
     * @param grid Grille du jeu
     * @param x Coordonnée X de la case dans la grille
     * @param y Coordonnée Y de la case dans la grille
     * @param cellSize Taille d'une case en pixels
     * @param gc Contexte graphique du canvas
     */
    private void drawBackGroundCell(Grid grid, int x, int y, double cellSize, GraphicsContext gc) {
        // Position des cellules sur le canvas
        double posX = x * cellSize;
        double posY = y * cellSize;

        // S'il y a une couleur dans la grille, elle est appliquée
        if (grid.getBackgroundColor(x, y) != null) {
            gc.setFill(grid.getBackgroundColor(x, y));
        } else {
            // Sinon la couleur est mise à TRANSPARENT
            gc.setFill(Color.TRANSPARENT);
        }

        // Le carré est dessiné avec la bonne couleur
        gc.fillRect(posX, posY, cellSize, cellSize);

        // S'il y a une image de texture, elle est dessinée par-dessus la couleur
        gc.drawImage(grid.getBackgroundImage(x, y), x * cellSize, y * cellSize, cellSize, cellSize);
    }

    /**
     * Sous-méthode permettant de dessiner les éléments d'une case (x, y) aux coordonnées (x, y) d'un canvas
     *
     * @param grid Grille du jeu
     * @param x Coordonnée X de la case dans la grille
     * @param y Coordonnée Y de la case dans la grille
     * @param cellSize Taille d'une case en pixels
     * @param gc Contexte graphique du canvas
     */
    private void drawElement(Grid grid, int x, int y, double cellSize, GraphicsContext gc) {
        ArrayList<Element> elements = grid.getElementsList(x, y);

        Collections.sort(elements);

        for (Element elt : elements) {
            // Position des éléments sur le canvas
            double posX = x * cellSize;
            double posY = y * cellSize;

            // Si l'élément a une couleur de fond, elle est appliquée
            if (elt.getColor() != null) {
                gc.setFill(elt.getColor());
            } else {
                // Sinon la couleur est mise à TRANSPARENT
                gc.setFill(Color.TRANSPARENT);
            }

            // L'élément est dessiné avec la bonne couleur
            gc.fillRect(posX, posY, cellSize, cellSize);

            // S'il y a une image de texture, elle est dessinée par-dessus la couleur
            gc.drawImage(elt.getImage(), posX, posY, cellSize, cellSize);
        }
    }

    /**
     * Construit la fenêtre d'affichage du jeu.
     *
     * @param grid Grille du jeu
     * @return L'objet SCENE de la fenêtre du jeu
     */
    private Scene buildScene(Grid grid) {

        StackPane root = new StackPane(canvasBuilder(grid));

        double sceneHeight = grid.getHeight() * grid.getCellSize();
        double sceneWidth = grid.getWidth() * grid.getCellSize();

        return new Scene(root, sceneWidth, sceneHeight);
    }

    /**
     * Définit le nom du jeu et de la fenêtre.
     *
     * @param gameName Nom du jeu
     */
    private void setGameName(String gameName) {
        this.gameName = gameName;
    }

    @Override
    public void init() {
        Grid.init(10, 20, 30);
        this.grid = Grid.getInstance();

        grid.setColorBackground(0, 2, Color.BLACK);

        grid.fillColorBackground(1, 3, 5, 8, Color.RED);

        TestElementJeton elt = new TestElementJeton();

        grid.addElement(5,4, elt);

        setGameName("Tetris");
    }

    @Override
    public void start(Stage primaryStage) {
        Scene scene = buildScene(grid);

        primaryStage.setTitle(gameName);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Lance l'application.
     */
    public static void openWindows() {
        launch();
    }
}