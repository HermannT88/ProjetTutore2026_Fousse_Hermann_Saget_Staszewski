import CompilationPackage.Compilation;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {
//            Compilation c = new Compilation("../test/Json/TestCorrect.json");
//            c.ecrireCode();
            HTTPServer.HttpServerManager.start();
            System.out.println("Serveur démarré");
        } catch (IOException e) {
            System.out.println("Erreur lors du démarrage du serveur : " + e.getMessage());
        }catch (NullPointerException e){
            System.out.println("Erreur dans la formation du blueprint");
        }
    }
}