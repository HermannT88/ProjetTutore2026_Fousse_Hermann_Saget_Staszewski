package Compilation;

import CompilationPackage.Compilation;
import GenerationJava.NodeBuildError;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class testsCompilation {

    private static final String json_noChildren = "TestIncorrectChildren.json";
    private static final String json_noId = "TestIncorrectId.json";
    private static final String json_noTypeParam = "TestIncorrectTypeParam.json";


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
}
