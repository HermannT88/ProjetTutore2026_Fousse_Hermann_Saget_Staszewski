package Display;

import GameElement.Grid;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameWindows extends Application {

    private String gameName;
    private Grid grid;


    private Canvas canvasBuilder(Grid grid) {

        double canvaHeight = grid.getHeight() * grid.getCellSize();
        double canvaWidth = grid.getWidth() * grid.getCellSize();

        Canvas canvas = new Canvas(canvaWidth, canvaHeight);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        for (int x = 0; x < grid.getWidth(); x++) {
            for (int y = 0; y < grid.getHeight(); y++) {

                double cellSize = grid.getCellSize();
                double posX = x * cellSize;
                double posY =  y * cellSize;

                if (grid.getBackgroundColor(x,y) != null) {
                    gc.setFill(grid.getBackgroundColor(x,y));
                } else {
                    gc.setFill(Color.TRANSPARENT);
                }

                gc.fillRect(posX, posY, cellSize, cellSize);

                gc.drawImage(grid.getBackgroundImage(x,y), x * cellSize, y * cellSize, cellSize, cellSize);
            }
        }

        return canvas;
    }

    private Scene buildScene(Grid grid) {

        StackPane root = new StackPane(canvasBuilder(grid));

        double sceneHeight = grid.getHeight() * grid.getCellSize();
        double sceneWidth = grid.getWidth() * grid.getCellSize();

        return new Scene(root, sceneWidth, sceneHeight);
    }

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

    public static void openWindows() {
        launch();
    }
}