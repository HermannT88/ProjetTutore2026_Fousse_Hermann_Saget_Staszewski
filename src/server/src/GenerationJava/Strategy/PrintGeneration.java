package GenerationJava.Strategy;

import CompilationPackage.InputOutput;
import CompilationPackage.Node;
import GenerationJava.NodeBuildError;

import java.util.ArrayList;
import java.util.Map;

public class PrintGeneration implements GenrationStrategy {
    @Override
    public String generateJava(Map<String, Node> children, ArrayList<InputOutput> param) {
            if(param.size()==1){
                StringBuilder code = new StringBuilder();
                // Je récupère le param à print
                String value = param.get(0).getValue();
                // Si c'est un string, je fais attention aux guillemets et saut de ligne
                if (param.get(0).getType().equals("STRING")) {
                    value = "\"" + value.replace("\n", "\\n") + "\"";
                }

                code.append("System.out.println(" + value  +");");
                // Parcours des enfants potentiels
                Node next = children.get("next");
                if (next != null) code.append(next.generateJava());
                return code.toString();
            }else{
                throw new NodeBuildError("Mauvaise construction du bloc print");
            }

    }

    public String getFileName(){
        return "Main.java";
    };
}
