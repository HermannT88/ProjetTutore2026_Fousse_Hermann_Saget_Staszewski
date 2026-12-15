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
        if (param.size() == 1 && children.containsKey("true") && children.containsKey("false")) {
            // L'argument est la condition
            code.append("if(").append(param.get(0).getValue()).append("){");
            // On retrouve chaque branche par le nom de sa sortie dans le blueprint
            code.append(children.get("true").generateJava());
            code.append("}else{");
            code.append(children.get("false").generateJava());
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
