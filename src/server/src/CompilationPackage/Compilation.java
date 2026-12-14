package CompilationPackage;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import GenerationJava.*;
import GenerationJava.Strategy.GenrationStrategy;
import com.google.gson.*;

public class Compilation {

    String filePath;
    ArrayList<Node> trees;

    public Compilation(String filePath) {
        this.filePath = filePath;
        trees = new ArrayList<>();
    }

    public void chargerProjet(String filePath) {
        this.filePath = filePath;
    }

    public void construireArbre() {

        // Lire le fichier JSON
        JsonObject json;
        try (FileReader reader = new FileReader(this.filePath)) {
            json = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return;
        }

        // Récupérer le tableau des noeuds
        JsonArray JsonNodes = json
                .getAsJsonObject("blueprint")
                .getAsJsonArray("noeuds");

        ArrayList<Node> nodes = new ArrayList<>();

        // Créer les noeuds
        for (JsonElement element : JsonNodes) {

            // Pour acceder aux éléments du json
            JsonObject objet = element.getAsJsonObject();

            String id = objet.get("id").getAsString();
            String typeName = objet.get("type").getAsString();



            // Création de la stratégie
            GenrationStrategy strategy = GenerationStrategyFactory.create(typeName);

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

            if(typeName.equals("ON_START")){
                trees.add(node);
            }
        }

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
        nodes.stream().forEach(node -> {
            System.out.println(node.toString());
        });
    }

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