package GameElement;

public class NullElementException extends RuntimeException {
    public NullElementException() {
        super("L'élément est null");
    }
}
