package Display;

import GameElement.Grid;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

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

        // Parcours de toute la grille
        for (int x = 0; x < grid.getWidth(); x++) {
            for (int y = 0; y < grid.getHeight(); y++) {

                double cellSize = grid.getCellSize();

                // Position des cellules sur le canvas
                double posX = x * cellSize;
                double posY =  y * cellSize;

                // S'il y a une couleur dans la grille, elle est appliquée
                if (grid.getBackgroundColor(x,y) != null) {
                    gc.setFill(grid.getBackgroundColor(x,y));
                } else {
                    // Sinon la couleur est mise à TRANSPARENT
                    gc.setFill(Color.TRANSPARENT);
                }

                // Le carré est dessiné avec la bonne couleur
                gc.fillRect(posX, posY, cellSize, cellSize);

                // S'il y a une image de texture, elle est dessinée par-dessus la couleur
                gc.drawImage(grid.getBackgroundImage(x,y), x * cellSize, y * cellSize, cellSize, cellSize);
            }
        }
        return canvas;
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
        Grid.init(25, 10, 20);
        this.grid = Grid.getInstance();

        grid.setColorBackground(0,2, Color.BLACK);

        grid.fillColorBackground(1,3,9,8, Color.RED);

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