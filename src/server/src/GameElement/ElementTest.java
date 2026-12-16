package GameElement;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class ElementTest extends Element{


    public ElementTest(int gridH, Color col) {
        super(gridH, col);
    }

    public ElementTest(int gridH, Image img) {
        super(gridH, img);
    }

    public ElementTest(int gridH, Color col, Image img) {
        super(gridH, col, img);
    }
}
