package GenerationJava;


// Erreur lors de la construction du type
public class NodeTypeError extends RuntimeException {
    public NodeTypeError(String message) {
        super(message);
    }
}
