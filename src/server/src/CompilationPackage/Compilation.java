package CompilationPackage;

import java.io.FileReader;
import java.util.ArrayList;

import GenerationJava.*;
import com.google.gson.*;

public class Compilation {

    String filePath;
    ArrayList<Node> trees;

    public void chargerProjet(String filePath) {
        this.filePath = filePath;
    }

    public void construireArbre(){

        // Lire le fichier JSON
        JsonObject json;
        try (FileReader reader = new FileReader(path)) {
            json = JsonParser.parseReader(reader).getAsJsonObject();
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

            // Récupération des paramètres et retours
            InputOutput params = new Gson().fromJson(objet.get("params"),InputOutput.class);
            InputOutput outputs = new Gson().fromJson(objet.get("return"),InputOutput.class);

            // Création du Node
            Node node = new Node(id, strategy, params, outputs);

            nodes.add(node);
        }

        for(JsonElement element : JsonNodes) {

        }

        return nodes;
    }
    }

}
