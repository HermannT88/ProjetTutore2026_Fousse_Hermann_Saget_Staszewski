import CompilationPackage.Compilation;
import HTTPServer.HttpServerManager;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
//        Compilation c = new Compilation("Test.json");
//        c.ecrireCode();
        try {
            HttpServerManager.start();
            System.out.println("Serveur démarré !");
        } catch (IOException e) {
            System.out.println("Erreur lors du démarrage du serveur : " + e.getMessage());
        }
    }
}