package GenerationJava.Strategy;

import CompilationPackage.InputOutput;
import CompilationPackage.Node;

import java.util.ArrayList;
import java.util.Map;

public class OnStartGeneration implements GenrationStrategy {

    @Override
    public String generateJava(Map<String, Node> children, ArrayList<InputOutput> param) {
        // Si rien n'est relié au démarrage, il n'y a aucune instruction à générer
        Node next = children.get("next");
        return next == null ? "" : next.generateJava();
    }


    @Override
    public String getFileName() {
        return "Main.java";
    }
}
