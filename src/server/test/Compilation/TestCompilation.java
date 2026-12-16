package Compilation;

import CompilationPackage.Compilation;
import CompilationPackage.InputOutput;
import CompilationPackage.JavaFileWriter;
import CompilationPackage.Node;
import GenerationJava.GenerationStrategyFactory;
import GenerationJava.NodeBuildError;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class testsCompilation {

    private static final String json_noChildren = "test/Json/TestIncorrectChildren.json";
    private static final String json_noId = "test/Json/TestIncorrectId.json";
    private static final String json_noTypeParam = "test/Json/TestIncorrectTypeParam.json";

    private static final String json_noType = "test/Json/TestIncorrectType.json";
    private static final String json_noParamIf = "test/Json/TestIncorrectParamIf.json";
    private static final String json_noParamPrint = "test/Json/TestIncorrectParamPrint.json";

    private static final String json_correct = "test/Json/TestCorrect.json";

    private static final String NOM_FICHIER = "TestGenere.java";
    private final Path fichierTest = Path.of(NOM_FICHIER);

    @BeforeEach
    @AfterEach
    void nettoyerFichier() throws IOException {
        Files.deleteIfExists(fichierTest);
    }

    private Compilation fromFile(String filePath) {
        return new Compilation(filePath);
    }

    @Test
    public void test1_constructionJSONIncorrect_noChildren(){
        Compilation compilation = fromFile(json_noChildren);
        assertThrows(NodeBuildError.class, compilation::construireArbre);
    }

    @Test
    public void test2_constructionJSONIncorrect_noId(){
        Compilation compilation = fromFile(json_noId);
        assertThrows(NullPointerException.class, compilation::construireArbre);
    }

    @Test
    public void test3_constructionJSONIncorrect_noTypeNoParam() {
        Compilation compilation = fromFile(json_noTypeParam);
        assertThrows(NullPointerException.class, compilation::construireArbre);
    }

    @Test
    public void test4_testBluePrintSansType(){
        Compilation c = new Compilation(json_noType);
        assertThrows(NullPointerException.class, () -> {c.construireArbre();});
    }

    @Test
    public void test5_testBluePrintSansParamIf(){
        Compilation c = new Compilation(json_noParamIf);
        assertThrows(NodeBuildError.class, () -> {c.ecrireCode();});
    }

    @Test
    public void test6_testBluePrintSansParamPrint(){
        Compilation c = new Compilation(json_noParamPrint);
        assertThrows(NodeBuildError.class, () -> {c.ecrireCode();});
    }

    @Test
    public void test7_testArbreNonVide(){
        Compilation c = new Compilation(json_correct);
        c.construireArbre();
        ArrayList<Node> tree = c.getTrees();
        assertNotNull(tree);
        // il y a un noeuds puisqu'il y a un blueprint
        assertEquals(1, tree.size());
    }

    @Test
    public void test8_testArbreNonVideEtNoeudsCorrects(){

        // Construction des noeuds valide

        // n1 : ON_START
        Node n1 = new Node(
                "0",
                GenerationStrategyFactory.create("ON_START"),
                new ArrayList<>(),
                new ArrayList<>()
        );

        // n2 : IF
        ArrayList<InputOutput> inputsIf = new ArrayList<>();
        inputsIf.add(new InputOutput("condition", "boolean", "true"));

        Node n2 = new Node(
                "1",
                GenerationStrategyFactory.create("IF"),
                inputsIf,
                new ArrayList<>()
        );

        // n3 : DISPLAY_VALUE (branche true)
        ArrayList<InputOutput> inputsVrai = new ArrayList<>();
        inputsVrai.add(new InputOutput("value", "string", "La condition est vraie"));

        Node n3 = new Node(
                "2",
                GenerationStrategyFactory.create("DISPLAY_VALUE"),
                inputsVrai,
                new ArrayList<>()
        );

        // n4 : DISPLAY_VALUE (branche false)
        ArrayList<InputOutput> inputsFaux = new ArrayList<>();
        inputsFaux.add(new InputOutput("value", "string", "La condition est fausse"));

        Node n4 = new Node(
                "3",
                GenerationStrategyFactory.create("DISPLAY_VALUE"),
                inputsFaux,
                new ArrayList<>()
        );

        // Connexions entre les noeuds
        HashMap<String, Node> enfantsN1 = new HashMap<>();
        enfantsN1.put("next", n2);
        n1.setChildren(enfantsN1);

        HashMap<String, Node> enfantsN2 = new HashMap<>();
        enfantsN2.put("true", n3);
        enfantsN2.put("false", n4);
        n2.setChildren(enfantsN2);

        ArrayList<Node> tree2 = new ArrayList<>();
        tree2.add(n1);
        tree2.add(n2);
        tree2.add(n3);
        tree2.add(n4);


        Compilation c = new Compilation(json_correct);
        c.construireArbre();
        ArrayList<Node> tree = c.getTrees();
        assertNotNull(tree);
        for (int i = 0; i < tree.size(); i++) {
            assertEquals(tree.get(i), tree2.get(i));
        }
    }

    @Test
    public void  test9_testMethodeEcritureCorrect_NomClasseSansExtensionEtCode() throws IOException {
        String code = "System.out.println(\"Bonjour\");";

        JavaFileWriter.ecrire(NOM_FICHIER, code);

        assertTrue(Files.exists(fichierTest), "Le fichier doit être créé");

        String contenu = Files.readString(fichierTest);
        assertTrue(contenu.startsWith("public class TestGenere {\n"),
                "Le fichier doit commencer par 'public class TestGenere {' sans '.java'");
        assertFalse(contenu.contains("TestGenere.java"),
                "Le nom de la classe ne doit pas contenir '.java'");
        assertTrue(contenu.contains(code),
                "Le fichier doit contenir le code attendu");
    }

    @Test
    public void test10_testMethodeEcritureCorrect_NouveauFichier() throws IOException {
        String code = "System.out.println(\"Hello\");";

        JavaFileWriter.ecrire(NOM_FICHIER, code);

        String attendu =
                "public class TestGenere {\n" +
                        "    public static void main(String[] args) {\n" +
                        "System.out.println(\"Hello\");\n" +
                        "    }\n" +
                        "}\n";

        assertEquals(attendu, Files.readString(fichierTest));
    }

    @Test
    public void test11_testMethodeEcritureCorrect_FichierExistant() throws IOException {
        String code1 = "System.out.println(\"Premier\");";
        String code2 = "System.out.println(\"Deuxieme\");";

        JavaFileWriter.ecrire(NOM_FICHIER, code1);
        JavaFileWriter.ecrire(NOM_FICHIER, code2);

        String contenu = Files.readString(fichierTest);
        assertTrue(contenu.contains(code1), "L'ancien code doit être conservé");
        assertTrue(contenu.contains(code2), "Le nouveau code doit être ajouté");
        assertTrue(contenu.trim().endsWith("}"), "La classe doit rester correctement fermée");
    }

    @Test
    public void test12_testEcritureMainJava() throws IOException {

        Compilation c = fromFile(json_correct);
        c.ecrireCode();

        // Lecture du fichier Main.java
        String contenu = Files.readString(Path.of("Main.java"));

        // Vérification du code généré
        assertTrue(contenu.contains("public class Main {"));
        assertTrue(contenu.contains("public static void main(String[] args) {"));
        assertTrue(contenu.contains("if(true){System.out.println(\"La condition est vraie\");}else{System.out.println(\"La condition est fausse\");}"));

    }
}
