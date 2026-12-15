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

    /**
     * Constructeur de la classe compilation
     * @param filePath le chemin du fichier
     */
    public Compilation(String filePath) {
        this.filePath = filePath;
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

        trees.clear();

        JsonArray JsonNodes = getJsonElements();
        if (JsonNodes == null) return;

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

        // Une destination contient l'id du noeud suivant et son port d'entrée
        record Destination(String nodeid, String port) {}
        Gson gson = new Gson();

        // Les noeuds Java et ceux du JSON sont dans le même ordre
        var indices = new java.util.HashMap<String, Integer>();
        for (int i = 0; i < nodes.size(); i++) {
            String id = nodes.get(i).getId();
            if (indices.put(id, i) != null) {
                throw new NodeBuildError("Identifiant de noeud en double : " + id);
            }
        }

        for (int i = 0; i < JsonNodes.size(); i++) {
            JsonObject noeud = JsonNodes.get(i).getAsJsonObject();
            String id = nodes.get(i).getId();
            if (!noeud.has("children") || !noeud.get("children").isJsonObject()) {
                throw new NodeBuildError("Le noeud " + id + " doit avoir un objet children");
            }

            // Chaque clé de children correspond à une sortie du noeud
            JsonObject children = noeud.getAsJsonObject("children");
            var sorties = NodeCatalog.executionPorts(noeud.get("type").getAsString(), false);
            for (String port : children.keySet()) {
                if (!sorties.contains(port) || !children.get(port).isJsonArray()) {
                    throw new NodeBuildError("Sortie d'exécution non prise en charge : " + id + "." + port);
                }
            }

            // On suit l'ordre du catalogue pour que le IF reçoive toujours vrai puis faux
            ArrayList<Node> childrenNodes = new ArrayList<>();
            for (String port : sorties) {
                JsonArray destinations = children.getAsJsonArray(port);
                if (destinations == null || destinations.isEmpty()) continue;
                if (destinations.size() > 1) {
                    throw new NodeBuildError("Plusieurs connexions sur la sortie " + id + "." + port);
                }

                // On retrouve l'enfant par son id puis on vérifie son port d'entrée
                Destination cible = gson.fromJson(destinations.get(0), Destination.class);
                Integer index = cible == null ? null : indices.get(cible.nodeid());
                if (index == null) {
                    throw new NodeBuildError("Enfant introuvable pour la sortie " + id + "." + port);
                }
                String type = JsonNodes.get(index).getAsJsonObject().get("type").getAsString();
                if (!NodeCatalog.executionPorts(type, true).contains(cible.port())) {
                    throw new NodeBuildError("Destination invalide pour la sortie " + id + "." + port);
                }
                childrenNodes.add(nodes.get(index));
            }
            nodes.get(i).setChildren(childrenNodes);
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