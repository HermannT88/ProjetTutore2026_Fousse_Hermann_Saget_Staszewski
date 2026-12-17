package GenerationJava;


// Erreur lors de la construction du noeud
public class NodeBuildError extends RuntimeException {
    public NodeBuildError(String message) {
        super(message);
    }
}
