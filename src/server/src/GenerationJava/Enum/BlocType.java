package GenerationJava.Enum;

public enum BlocType {

    // Événements
    ON_START,
    ON_KEY_PRESSED,
    ON_CELL_CLICKED,
    EVENT_ON_TICK,

    // Structures de contrôle
    BLOC,
    IF,
    SWITCH,
    FOR,
    FOR_EACH,
    WHILE,
    RETURN,

    // Variables et données
    DECLARE_VARIABLE,
    GET_VARIABLE,
    ASSIGN_VARIABLE,
    CONSTANT,
    CREATE_ARRAY,
    GET_ARRAY_LENGTH,
    GET_ARRAY_ITEM,
    SET_ARRAY_ITEM,
    CREATE_LIST,
    ADD_LIST_ITEM,
    REMOVE_LIST_ITEM,
    CLASS,
    CREATE_INSTANCE,
    GET_ATTRIBUTE,
    SET_ATTRIBUTE,
    DEFINE_ENUM,
    ENUM_VALUE,

    // Calculs, comparaisons et opérateurs logiques
    ADD,
    SUBTRACT,
    MULTIPLY,
    DIVIDE,
    MODULO,
    EQUAL,
    NOT_EQUAL,
    LESS_THAN,
    GREATER_THAN,
    LESS_THAN_OR_EQUAL,
    GREATER_THAN_OR_EQUAL,
    AND,
    OR,
    NOT,
    RANDOM_NUMBER,

    // Fonctions
    DEFINE_FUNCTION,
    CALL_FUNCTION,
    GET_FUNCTION_PARAMETER,

    // Grille et éléments du jeu
    CREATE_COORDINATES,
    GET_CELL,
    GET_CELL_NEIGHBORS,
    GET_CELL_PROPERTY,
    SET_CELL_PROPERTY,
    GET_CELL_STATE,
    SET_CELL_STATE,
    MOVE_ELEMENT,

    // Affichage
    SET_CELL_COLOR,
    SET_CELL_IMAGE,
    SET_ELEMENT_Z_INDEX,
    DISPLAY_TEXT,
    DISPLAY_VALUE
}