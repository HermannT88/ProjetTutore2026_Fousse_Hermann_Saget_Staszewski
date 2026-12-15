package GenerationJava.Strategy;
import CompilationPackage.InputOutput;
import CompilationPackage.Node;
import GenerationJava.NodeBuildError;

import java.util.ArrayList;
import java.util.Map;

public class IfGeneration implements GenrationStrategy {

    @Override
    public String generateJava(Map<String, Node> children, ArrayList<InputOutput> param) {
        StringBuilder code = new StringBuilder();
        if(param.size()==1 && children.size()==2){
            // L'argument est la condition
            StringBuilder append = code.append("if(").append(param.get(0).getValue()).append("){");
            // Le premier enfant est celui qui respecte la condition
            code.append(children.get(0).generateJava());
            code.append("}else{");
            // Le second est celui qui intervient dans le else
            code.append(children.get(1).generateJava());
            code.append("}");
            return code.toString();
        }else {
            throw new NodeBuildError("Erreur dans le nombre de condition ou d'enfants");
        }

    }
    public String getFileName(){
        return "Main.java";
    };
}
