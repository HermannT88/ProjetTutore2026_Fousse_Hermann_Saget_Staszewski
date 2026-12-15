package CompilationPackage;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** 
 * Types de noeuds partagés entre l'éditeur et le compilateur. 
 */
public final class NodeCatalog {
    // Tous les les noeuds dispos dans le logiciel sont définis dans le fichier nodes.json
    private static final JsonObject NODES = loadNodes();
    public static final Set<String> TYPES = Set.copyOf(NODES.keySet());

    /**
     * @param type Type du noeud dans le catalogue.
     * @param inputs Vrai pour les entrées, faux pour les sorties.
     * @return Les identifiants des ports d'exécution dans l'ordre du catalogue.
     */
    static List<String> executionPorts(String type, boolean inputs) {
        JsonObject noeud = NODES.getAsJsonObject(type);
        var ports = noeud.getAsJsonArray(inputs ? "inputs" : "outputs");
        List<String> ids = new ArrayList<>();

        // On garde seulement les ports d'exécution dans l'ordre du JSON (vrai puis faux pour le IF)
        for (var element : ports) {
            JsonObject port = element.getAsJsonObject();
            if (port.get("kind").getAsString().equals("BLOC")) {
                ids.add(port.get("id").getAsString());
            }
        }
        return List.copyOf(ids);
    }

    /**
     * Charge tout les noeuds à partir du JSON
     * @return Les définitions des noeuds par type.
     */
    private static JsonObject loadNodes() {
        // Lis le fichier JSON
        var stream = NodeCatalog.class.getResourceAsStream("/blueprint/nodes.json");
        if (stream == null) {
            throw new IllegalStateException("Catalogue de noeuds introuvable");
        }

        // lis le fichier
        try (var r = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(r).getAsJsonObject();
        } catch (IOException e) {
            throw new UncheckedIOException("Impossible de lire le catalogue des noeuds", e);
        }
    }
}
