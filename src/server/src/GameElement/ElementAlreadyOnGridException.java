package GameElement;

public class ElementAlreadyOnGridException extends RuntimeException {
    public ElementAlreadyOnGridException() {
        super("L'élément est déjà présent sur la grille.");
    }
}
