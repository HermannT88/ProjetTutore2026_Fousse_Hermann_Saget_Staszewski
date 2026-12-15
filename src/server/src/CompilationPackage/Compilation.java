package CompilationPackage;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import GenerationJava.*;
import GenerationJava.Strategy.GenrationStrategy;
import com.google.gson.*;

public class Compilation {

    private String filePath;
    private ArrayList<Node> trees; // Noeuds à la racine du blueprint
    private JsonArray jsonNodes;

    /**
     * Constructeur de la classe compilation avec un chemin de fichier
     * @param filePath le chemin du fichier
     */
    public Compilation(String filePath) {
        this.filePath = filePath;
        trees = new ArrayList<>();
    }

    /**
     * Constructeur de la classe compilation avec les noeuds sous forme de json
     * @param jsonNodes
     */
    public Compilation(JsonArray jsonNodes) {
        this.jsonNodes = jsonNodes;
        trees = new ArrayList<>();
    }

    /**
     * Méthode pour charger un projet
     * @param filePath chemin du nouveau projet
     */
    public void chargerProjet(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Méthdoe pour construire l'arbre de noeuds à partir du JSON
     */
    public void construireArbre() {

        JsonArray JsonNodes;
        if (this.jsonNodes != null) {
            JsonNodes = this.jsonNodes;
        } else {
            JsonNodes = getJsonElements();
        }

        trees.clear();
        if (JsonNodes == null) {
            return;
        }

        ArrayList<Node> nodes = new ArrayList<>();

        // Créer les noeuds
        for (JsonElement element : JsonNodes) {

            // Pour acceder aux éléments du json
            JsonObject objet = element.getAsJsonObject();

            // Récupération des éléments simples
            String id = objet.get("id").getAsString();
            String typeName = objet.get("type").getAsString();

            // Création de la stratégie
            GenrationStrategy strategy = GenerationStrategyFactory.create(typeName);

            // Récupération des éléments complexes
            ArrayList<InputOutput> inputs = new ArrayList<>();
            ArrayList<InputOutput> outputs = new ArrayList<>();
            JsonArray params = objet.getAsJsonArray("params");
            Gson gson = new Gson();

            // Récupération des entrées
            if (params != null) {
                for (JsonElement param : params) {
                    inputs.add(gson.fromJson(param, InputOutput.class));
                }
            }

            // Récupération des sorties
            JsonArray returns = objet.getAsJsonArray("return");

            if (returns != null) {
                for (JsonElement retour : returns) {
                    outputs.add(gson.fromJson(retour, InputOutput.class));
                }
            }

            // Création du Node
            Node node = new Node(id, strategy, inputs, outputs);

            nodes.add(node);

            // Liste des noeuds racines
            if(typeName.equals("ON_START")){
                trees.add(node);
            }
        }
        trouverEnfants(JsonNodes, nodes);
    }

    /**
     * Méthode qui va trouver les enfants des noeuds et modifieur leur liste d'enfant
     * @param JsonNodes les noeuds sous formes de JSON
     * @param nodes Liste des noeuds concrets
     */
    private static void trouverEnfants(JsonArray JsonNodes, ArrayList<Node> nodes) {

        int countElt = 0;

        for (JsonElement element : JsonNodes) {

            // Je récupère les id des enfants
            ArrayList childrenIds = new Gson().fromJson(element.getAsJsonObject().get("children"), ArrayList.class);
            ArrayList<Node> childrenNodes = new ArrayList<>();
            System.out.println("ID du noeud : " + nodes.get(countElt).getId());
            System.out.println("IDs des enfants : " + childrenIds);
            // Pour chaque élément de la liste d'id, j'ajoute le noeud correspondant
            if (childrenIds != null) {
                childrenIds.stream().forEach(id -> {
                    String childId = ((JsonObject) new Gson().toJsonTree(id)).get("nodeid").getAsString();
                    // Je filtre pour trouver le noeud avec cet id
                    nodes.stream()
                            .filter(currentNode -> childId.equals(currentNode.getId()))
                            .findFirst()
                            .ifPresent(childrenNodes::add);
                });
                nodes.get(countElt).setChildren(childrenNodes);
            } else {
                nodes.get(countElt).setChildren(new ArrayList<>());
            }
            countElt++;
        }
    }

    /**
     * Méthode pour récuperer les éléments sous la forme d'un jsonObject et les stockées dans une liste
     * @return
     */
    private JsonArray getJsonElements() {
        // Lire le fichier JSON
        JsonObject json;
        try (FileReader reader = new FileReader(this.filePath)) {
            json = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return null;
        }

        // Récupérer le tableau des noeuds
        JsonArray JsonNodes = json
                .getAsJsonObject("blueprint")
                .getAsJsonArray("noeuds");
        return JsonNodes;
    }

    /**
     * Méthode pour écrire le code d'un blueprint depuis le fichier JSON
     */
    public void ecrireCode(){
        this.construireArbre();
        for(Node node : trees){
            String fileName = node.getType().getFileName();
            try {
                JavaFileWriter.ecrire(fileName,node.generateJava());
            }catch (IOException e){
                System.out.println("Fichier introuvable : " + fileName);
            }
        }
    }
}