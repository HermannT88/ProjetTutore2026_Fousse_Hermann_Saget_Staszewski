package GenerationJava.Strategy;
import CompilationPackage.InputOutput;
import CompilationPackage.Node;
import java.util.ArrayList;

public interface GenrationStrategy {

    // La méthode de génération prends la liste des enfants du noeud en paramêtre, pour générer le java
    // correctement dans une condition par exemple, en écrivant le bloc if, le code des enfatns puis le code else
    public abstract String generateJava(ArrayList<Node> children, ArrayList<InputOutput> param);

    public abstract String getFileName();

}
