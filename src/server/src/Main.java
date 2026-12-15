import CompilationPackage.Compilation;
import HTTPServer.HttpServerManager;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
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