package CompilationPackage;

import java.util.ArrayList;

// Classe qui formalise la liste des paramêtres d'entrés et les retours de blueprint

public class InputOutput {
    private String name;
    private String type;
    private String value;

    /**
     * Constructeur de la classe
     * @param name le nom de la variable en entrée ou en sortie
     * @param type le type de cette variable
     * @param value la valeur associée
     */
    public InputOutput(String name, String type, String value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    /**
     * Getter du nom de la variable
     * @return
     */
    public String getName() {
        return this.name;
    }

    /**
     * Getter de la valeur de la variable
     * @return
     */
    public String getValue() {
        return this.value;
    }

    /**
     * Getter du type de la variable
     * @return
     */
    public String getType() {
        return this.type;
    }
}