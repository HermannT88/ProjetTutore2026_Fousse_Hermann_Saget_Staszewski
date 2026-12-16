package Compilation;

import CompilationPackage.Compilation;
import CompilationPackage.InputOutput;
import CompilationPackage.Node;
import GenerationJava.GenerationStrategyFactory;
import GenerationJava.NodeBuildError;
import org.junit.jupiter.api.Test;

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
}
