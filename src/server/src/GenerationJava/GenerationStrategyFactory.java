package GenerationJava;

public class GenerationStrategyFactory {

    public static GenrationStrategy create(String type) {
        return switch (type) {
            case "BLOC" -> new BlocGeneration();
            case "IF" -> new IfGeneration();
            case "CLASS" -> new ClassGeneration();
            default -> throw new NodeTypeError("Type de génération inconnu : " + type);
        };
    }
}
