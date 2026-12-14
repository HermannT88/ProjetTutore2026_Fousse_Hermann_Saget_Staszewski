package GenerationJava;

import GenerationJava.Strategy.*;

public class GenerationStrategyFactory {

    /**
     * Méthode pour créer les différents types de de noeud en fonction de celui reçu dans le JSON
     * @param type
     * @return le type de noeud
     */
    public static GenrationStrategy create(String type) {
        return switch (type) {
            case "ON_START" -> new OnStartGeneration();
            case "BLOC" -> new BlocGeneration();
            case "IF" -> new IfGeneration();
            case "CLASS" -> new ClassGeneration();
            case "PRINT" -> new PrintGeneration();
            default -> throw new NodeTypeError("Type de génération inconnu : " + type);
        };
    }
}
