package GenerationJava.Enum;

public enum VariableType {
    // reprend les mêmes noms que ceux utilisés dans le front
    BOOLEAN("boolean"),
    NUMBER("number"),
    STRING("string"),
    ARRAY("array"),
    LIST("list");

    public final String value;

    /**
     * @param value Nom du type dans le JSON du projet.
     */
    VariableType(String value) {
        this.value = value;
    }
}
