package GenerationJava.Strategy;

import CompilationPackage.InputOutput;
import CompilationPackage.Node;

import java.util.ArrayList;
import java.util.Map;

public class BlocGeneration implements GenrationStrategy {
    @Override
    public String generateJava(Map<String, Node> children, ArrayList<InputOutput> param) {
        return "";
    }

    public String getFileName(){
        return "Main.java";
    };

}
