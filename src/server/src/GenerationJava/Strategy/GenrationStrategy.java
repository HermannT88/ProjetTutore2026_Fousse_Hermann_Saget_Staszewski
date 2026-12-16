package GenerationJava.Strategy;
import CompilationPackage.InputOutput;
import CompilationPackage.Node;
import java.util.ArrayList;
import java.util.Map;

public interface GenrationStrategy {

    // La méthode de génération prends les enfants par sortie du noeud en paramêtre, pour générer le java
    // correctement dans une condition par exemple, en écrivant le bloc if, le code des enfatns puis le code else

    /**
     * Méthode qui génère le java selon le comportement voulu
     * @param children Noeud suivant pour chaque sortie d'exécution reliée.
     * @param param
     * @return le code sous la forme d'un string
     */
    public abstract String generateJava(Map<String, Node> children, ArrayList<InputOutput> param);


    /**
     * Méthode qui donne le ficheir dans lequel on veut écrire le code
     * @return nom du fichier
     */
    public abstract String getFileName();

}
