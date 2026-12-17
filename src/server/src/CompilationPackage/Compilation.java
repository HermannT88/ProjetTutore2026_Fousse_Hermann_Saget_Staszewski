package CompilationPackage;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import GenerationJava.*;
import GenerationJava.Strategy.GenrationStrategy;
import com.google.gson.*;

public class Compilation {

    private String filePath;
    private ArrayList<Node> trees; // Noeuds à la racine des blueprints
    private JsonArray blueprints;

    /**
     * Constructeur de la classe compilation
     * @param filePath le chemin du fichier
     */
    public Compilation(String filePath) {
        this.filePath = filePath;
        trees = new ArrayList<>();
    }

    /**
     * Compile directement les blueprints envoyés par le frontend.
     * @param blueprints Tableau des blueprints du projet.
     */
    public Compilation(JsonArray blueprints) {
        this.blueprints = blueprints;
        trees = new ArrayList<>();
    }

    /**
     * Méthode pour charger un projet
     * @param filePath chemin du nouveau projet
     */
    public void chargerProjet(String filePath) {
        this.blueprints = null;
        this.filePath = filePath;
    }

    /**
     * Construit les arbres des blueprints reçus.
     */
    public void construireArbre() {
        trees.clear();

        // Le fichier de test et la requête HTTP utilisent le même tableau de blueprints
        JsonArray projet = this.blueprints;
        if (projet == null) {
            try (FileReader reader = new FileReader(this.filePath)) {
                projet = JsonParser.parseReader(reader).getAsJsonArray();
            } catch (IOException e) {
                System.out.println(e.getMessage());
                return;
            }
        }

        // Les identifiants des noeuds sont propres à chaque blueprint
        for (JsonElement blueprint : projet) {
            construireBlueprint(blueprint.getAsJsonObject().getAsJsonArray("noeuds"));
        }
    }

    /**
     * Relie les noeuds d'un même blueprint et ajoute ses racines au projet.
     * @param JsonNodes les noeuds du blueprint
     * @throws NullPointerException si il manque des informations dans le blueprint
     */
    private void construireBlueprint(JsonArray JsonNodes) throws NullPointerException{
        ArrayList<Node> nodes = new ArrayList<>();

        // Créer les noeuds
        for (JsonElement element : JsonNodes) {

            // Accéder aux éléments du JSON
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
                if (typeName.equals("ON_START")) {
                    trees.add(node);
                }
            }

        trouverEnfants(JsonNodes, nodes);
    }

    /**
     * Associe chaque sortie d'exécution au noeud suivant.
     * @param JsonNodes les noeuds sous formes de JSON
     * @param nodes Liste des noeuds concrets
     */
    private static void trouverEnfants(JsonArray JsonNodes, ArrayList<Node> nodes) {

        // Une destination contient l'id du noeud suivant et son port d'entrée
        record Destination(String nodeid, String port) {}
        Gson gson = new Gson();

        // Les noeuds Java et ceux du JSON sont dans le même ordre
        var indices = new HashMap<String, Integer>();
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
            var childrenNodes = new HashMap<String, Node>();
            for (String port : children.keySet()) {
                if (!sorties.contains(port) || !children.get(port).isJsonArray()) {
                    throw new NodeBuildError("Sortie d'exécution non prise en charge : " + id + "." + port);
                }

                JsonArray destinations = children.getAsJsonArray(port);
                if (destinations.isEmpty()) continue;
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
                childrenNodes.put(port, nodes.get(index));
            }
            nodes.get(i).setChildren(childrenNodes);
        }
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

    /**
     * Méthode pour récuperer l'attribut trees
     * @return l'arbre des premiers noeuds de chaque blueprint
     */
    public ArrayList<Node> getTrees() {
        return trees;
    }
}