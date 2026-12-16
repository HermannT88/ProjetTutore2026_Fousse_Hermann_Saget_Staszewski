package CompilationPackage;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

// Classe qui formalise la liste des paramêtres d'entrés et les retours de blueprint

public class InputOutput {
    private String name;
    private String type;
    private JsonElement source;

    /**
     * Constructeur de la classe
     * @param name le nom de la variable en entrée ou en sortie
     * @param type le type de cette variable
     * @param source la valeur associée
     */
    public InputOutput(String name, String type, String source) {
        this.name = name;
        this.type = type;
        this.source = new JsonPrimitive(source);
    }

    /**
     * Getter du nom de la variable
     * @return
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return La valeur littérale du paramètre.
     */
    public String getValue() {
        // TODO : récupérer la valeur du noeud relié à ce paramètre.
        if (source.isJsonObject()) {
            throw new UnsupportedOperationException("Les connexions de données ne sont pas encore gérées");
        }
        return source.getAsString();
    }

    /**
     * Getter du type de la variable
     * @return
     */
    public String getType() {
        return this.type;
    }
}
