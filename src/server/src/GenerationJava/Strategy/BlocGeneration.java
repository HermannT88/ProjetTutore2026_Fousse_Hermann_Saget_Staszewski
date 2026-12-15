package GenerationJava.Strategy;

import CompilationPackage.InputOutput;
import CompilationPackage.Node;

import java.util.ArrayList;

public class BlocGeneration implements GenrationStrategy {
    @Override
    public String generateJava(ArrayList<Node> children,ArrayList<InputOutput> param) {
        return "";
    }

    public String getFileName(){
        return "Main.java";
    };

}
