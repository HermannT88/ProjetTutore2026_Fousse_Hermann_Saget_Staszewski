package GameElement;

public class ElementAlreadyHereException extends RuntimeException {
    public ElementAlreadyHereException() {
        super("L'élément est déjà présent sur la grille.");
    }
}
