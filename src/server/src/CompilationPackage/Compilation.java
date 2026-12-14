package CompilationPackage;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import GenerationJava.*;
import com.google.gson.*;

public class Compilation {

    String filePath;
    ArrayList<Node> trees;

    public Compilation(String filePath) {
        this.filePath = filePath;
    }

    public void chargerProjet(String filePath) {
        this.filePath = filePath;
    }

    public void construireArbre(){

        // Lire le fichier JSON
        JsonObject json;
        try (FileReader reader = new FileReader(this.filePath)) {
            json = JsonParser.parseReader(reader).getAsJsonObject();
        }catch(IOException e){
            System.out.println(e.getMessage());
            return;
        }

        // Récupérer le tableau des noeuds
        JsonArray JsonNodes = json
                .getAsJsonObject("Blueprint")
                .getAsJsonArray("Noeuds");

        ArrayList<Node> nodes = new ArrayList<>();

        // Créer les noeuds
        for (JsonElement element : JsonNodes) {

            // Pour acceder aux éléments du json
            JsonObject objet = element.getAsJsonObject();

            Boolean first = objet.get("first").getAsBoolean();
            String id = objet.get("id").getAsString();
            String typeName = objet.get("type").getAsString();

            // Création de la stratégie
            GenrationStrategy strategy = GenerationStrategyFactory.create(typeName);

            // Récupération des paramètres et retours différents car c'est eux mêmes des types

            // Liste brute
            ArrayList InputList = new Gson().fromJson(objet.get("params"), ArrayList.class);
            ArrayList<InputOutput> inputs = new ArrayList<>();

            // Liste formatée avec des params
            InputList.stream().map(p -> new Gson().fromJson(new Gson().toJson(p), InputOutput.class))
                    .forEach(inputs::add);

            // Retours

            // Liste brute
            ArrayList OutputList = new Gson().fromJson(objet.get("params"), ArrayList.class);
            ArrayList<InputOutput> outputs = new ArrayList<>();

            // Liste formatée avec des retours
            OutputList.stream().map(p -> new Gson().fromJson(new Gson().toJson(p), InputOutput.class))
                    .forEach(outputs::add);

            // Création du Node
            Node node = new Node(id, strategy, inputs, outputs);

            nodes.add(node);
        }

        int countElt = 0;

        for(JsonElement element : JsonNodes) {

            // Je récupère les id des enfants
            ArrayList childrenIds = new Gson().fromJson(element.getAsJsonObject().get("children"),ArrayList.class);
            ArrayList<Node> childrenNodes = new ArrayList<>();
            System.out.println("ID du noeud : " + nodes.get(countElt).getId());
            System.out.println("IDs des enfants : " + childrenIds);
            // Pour chaque élément de la liste d'id, j'ajoute le noeud correspondant
            if (childrenIds != null) {
                childrenIds.stream().forEach(id -> {
                    // Je récupère l'id qui est sous le format InputsID
                    String childId = ((JsonObject) new Gson().toJsonTree(id)).get("InputsId").getAsString();
                    // Je filtre pour trouver le noeud avec cet id
                    nodes.stream()
                            .filter(currentNode -> childId.equals(currentNode.getId()))
                            .findFirst()
                            .ifPresent(childrenNodes::add);
                });
                nodes.get(countElt).setChildren(childrenNodes);
            }else{
                nodes.get(countElt).setChildren(new ArrayList<>());
            }
            countElt++;
        }
        nodes.stream().forEach(node -> {
            System.out.println(node.toString());
        });
    }
    }
