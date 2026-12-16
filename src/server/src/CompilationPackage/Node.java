package CompilationPackage;

import GenerationJava.Strategy.GenrationStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// Classe qui représente les noeuds de l'arbre

public class Node {

    private String id;
    private GenrationStrategy type; // Le type de bloc auquel correspond le noeud
    private ArrayList<InputOutput> inputs; // Les parametres d'entrés du noeud
    private ArrayList<InputOutput> outputs; // Les retours possible d'un bloc de code
    private Map<String, Node> children; // Chaque sortie d'exécution reliée donne le noeud suivant


    /**
     * Constructeur de la classe noeud
     * @param id
     * @param type
     * @param inputs
     * @param outputs
     */
    public Node(String id, GenrationStrategy type, ArrayList<InputOutput> inputs, ArrayList<InputOutput> outputs) {
        this.id = id;
        this.type = type;
        this.inputs = inputs;
        this.outputs = outputs;
        this.children = new HashMap<>();
    }

    /**
     * Fonction qui va permettre de générer le code de tous les noeuds enfants ainsi que du noeud actuel
     *
     * @return le code en string qui résulte du parcours de ce blueprint
     */
    public String generateJava() {

        StringBuilder code = new StringBuilder();
        // Générer le Java du nœud courant et ses enfants
        code.append(this.type.generateJava(this.children,this.inputs));
        return code.toString();
    }

    /**
     * Getter de la table des enfants du noeud
     * @return les enfants par port de sortie
     */
    public Map<String, Node> getEnfants(){
        return this.children;
    }

    /**
     * Setter de la table des enfants du noeud
     */
    public void setChildren(Map<String, Node> children) {
        this.children = children;
    }

    /**
     * Getter de l'id du noeud
     * @return l'id du noeud
     */
    public String getId() {
        return id;
    }

    /**
     * Getter du type du noeud
     * @return le type du noeud
     */
    public GenrationStrategy getType() {
        return type;
    }

    /**
     * Méthode equals de la classe noeud
     * @param obj Noeud avec lequel on compare ce noeud
     * @return
     */
    @Override
    public boolean equals(Object obj) {
        Node n = (Node)obj;
        return this.id.equals(n.id);
    }
}
