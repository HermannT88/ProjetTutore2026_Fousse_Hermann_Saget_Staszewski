package GenerationJava.Strategy;

import CompilationPackage.InputOutput;
import CompilationPackage.Node;

import java.util.ArrayList;

public class OnStartGeneration implements GenrationStrategy {

    @Override
    public String generateJava(ArrayList<Node> children, ArrayList<InputOutput> param) {
        StringBuilder blueprint = new StringBuilder();
        for(Node node : children){
            blueprint.append(node.generateJava());
        }
        return blueprint.toString();
    }

    @Override
    public String getFileName() {
        return "Main.java";
    }
}
