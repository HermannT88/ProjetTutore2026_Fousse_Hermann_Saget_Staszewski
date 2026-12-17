package GameElement;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class ElementTest extends Element{


    public ElementTest(int zIndex, Color col) {
        super(zIndex, col);
    }

    public ElementTest(int zIndex, Image img) {
        super(zIndex, img);
    }

    public ElementTest(int zIndex, Color col, Image img) {
        super(zIndex, col, img);
    }
}
