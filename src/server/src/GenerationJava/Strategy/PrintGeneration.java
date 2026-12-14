package GenerationJava.Strategy;

import CompilationPackage.InputOutput;
import CompilationPackage.Node;
import GenerationJava.NodeBuildError;

import java.util.ArrayList;

public class PrintGeneration implements GenrationStrategy {
    @Override
    public String generateJava(ArrayList<Node> children,ArrayList<InputOutput> param) {
            if(param.size()==1){
                StringBuilder code = new StringBuilder();
                code.append("System.out.println(" + param.get(0).getValue() +");");
                for(Node node : children){
                    code.append(node.generateJava());
                }
                return code.toString();
            }else{
                throw new NodeBuildError("Mauvaise construction du bloc Print");
            }

    }

    public String getFileName(){
        return "Main.java";
    };
}
