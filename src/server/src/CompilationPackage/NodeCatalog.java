package CompilationPackage;

import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Set;

/** 
 * Types de noeuds partagés entre l'éditeur et le compilateur. 
 */
public final class NodeCatalog {
    // Tous les les noeuds dispos dans le logiciel sont définis dans le fichier nodes.json
    public static final Set<String> TYPES = loadTypes();

    /**
     * Charge tout les noeuds à partir du JSON
     * @return L'ensemble des types de noeuds.
     */
    private static Set<String> loadTypes() {
        // Lis le fichier JSON
        var stream = NodeCatalog.class.getResourceAsStream("/blueprint/nodes.json");
        if (stream == null) {
            throw new IllegalStateException("Catalogue de noeuds introuvable");
        }

        // lis le fichier
        try (var r = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            // JSON est un dict, et comme tout les noeuds sont définis à la racine du JSON, on prend
            // seulement toutes les clés du dict pour avoir la liste des noeuds. (keySet)
            return Set.copyOf(JsonParser.parseReader(r).getAsJsonObject().keySet());
        } catch (IOException e) {
            throw new UncheckedIOException("Impossible de lire le catalogue des noeuds", e);
        }
    }
}
