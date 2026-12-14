package CompilationPackage;

import GenerationJava.Strategy.GenrationStrategy;

import java.util.ArrayList;

public class Node {

    private String id;
    private GenrationStrategy type;
    private ArrayList<InputOutput> inputs;
    private ArrayList<InputOutput> outputs;
    private ArrayList<Node> children;



    public Node(String id, GenrationStrategy type, ArrayList<InputOutput> inputs, ArrayList<InputOutput> outputs) {
        this.id = id;
        this.type = type;
        this.inputs = inputs;
        this.outputs = outputs;
        this.children = new ArrayList<Node>();
    }

    public String generateJava() {

        StringBuilder code = new StringBuilder();
        // Générer le Java du nœud courant et ses enfants
        code.append(this.type.generateJava(this.children,this.inputs));
        return code.toString();
    }

    public ArrayList<Node> getEnfants(){
        return this.children;
    }

    public void setChildren(ArrayList<Node> children) {
        this.children = children;
    }

    public String getId() {
        return id;
    }

    public GenrationStrategy getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Node{" +
                "id='" + id + '\'' +
                ", type=" + type +
                ", inputs=" + inputs +
                ", outputs=" + outputs +
                ", children=" + children +
                '}';
    }

}
