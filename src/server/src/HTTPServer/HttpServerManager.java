package Server;

import CompilationPackage.Compilation;
import HTTPServer.Response;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class HttpServerManager {

    static Gson gson = new Gson();

    public static void start() throws IOException {

        HttpServer server = HttpServer.create(new InetSocketAddress(5457), 0);





        server.createContext("/projects", exchange -> {

            // Autorise les requêtes provenant du frontend
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");

            // Vérifie que la méthode utilisée est forcément un get
            if (!exchange.getRequestMethod().equalsIgnoreCase("GET")) {
                // Sinon, on renvoie une erreur sans reponse
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
                return;
            }

            try{
                File dossier = new File("projets");

                // Créer le dossier s'il n'existe pas
                dossier.mkdirs();

                File[] listeFiles = dossier.listFiles();

                // Récupérer tous les fichiers JSON
                JsonArray projects = new JsonArray();

                // Pour chaque fichier du dossier, je recupère son contenu et je le parse en json
                for(File file : listeFiles){
                    if( file.isFile() && file.getName().endsWith(".json")){
                        FileInputStream input = new FileInputStream(file);
                        String content = new String(input.readAllBytes(), StandardCharsets.UTF_8);
                        input.close();
                        JsonParser parser = new JsonParser();
                        JsonObject  parseContent = parser.parse(content).getAsJsonObject();
                        projects.add(parseContent);
                    }
                }

                // Construction de la réponse
                Response resultat = new Response(
                        200,
                        "",
                        false,
                        projects
                );

                String response = gson.toJson(resultat);

                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, 0);
                exchange.getResponseBody().write(response.getBytes(StandardCharsets.UTF_8));

            } catch (Exception e) {
                Response resultat = new Response(
                        500,
                        "Erreur lors de la récupération des projets",
                        true,
                        null
                );

                String response = gson.toJson(resultat);
                byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(500, bytes.length);
                exchange.getResponseBody().write(bytes);

            } finally {
                exchange.close();
            }
        });

        server.start();
    }
}