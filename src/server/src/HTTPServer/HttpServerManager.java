package HTTPServer;

import CompilationPackage.Compilation;
import com.google.gson.*;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;


import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class HttpServerManager {

    static Gson gson = new Gson();

    /**
     * Méthode nécessaire pour accepter les requêtes HTTP et venant de localhost
     * On a trouvé la solution là sur StackOverflow
     */
    private static boolean accepterRequete(HttpExchange exchange, String method) throws IOException {
        var headers = exchange.getResponseHeaders();
        headers.set("Access-Control-Allow-Origin", "*");
        headers.set("Access-Control-Allow-Methods", method + ", OPTIONS");
        headers.set("Access-Control-Allow-Headers", "*");

        if (exchange.getRequestMethod().equals(method)) return true;

        exchange.sendResponseHeaders(exchange.getRequestMethod().equals("OPTIONS") ? 204 : 405, -1);
        exchange.close();
        return false;
    }

    /**
     * Méthode qui va lancer le serveur avec le dossier par défaut projects
     * @throws IOException
     */
    public static void start() throws IOException {
        start("projets");
    }


    /**
     * Méthode qui va lancer le serveur http, elle dispose de tous les endpoints
     * @throws IOException
     */
    public static void start(String dossierProject) throws IOException {

        HttpServer server = HttpServer.create(new InetSocketAddress(5457), 0);

        // endpoint permettant la récupération de tous les projets de l'utilisateur
        server.createContext("/projects", exchange -> {

            if (!accepterRequete(exchange, "GET")) return;

            try{
                File dossier = new File(dossierProject);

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
                        JsonObject parseContent =
                        JsonParser.parseString(content).getAsJsonObject();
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

        // endpoint permettant de sauvegarder un projet
        server.createContext("/save", exchange -> {
            if (!accepterRequete(exchange, "POST")) return;
            try {
                // Lire le JSON reçu
                String content = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);

                // Récupérer le nom du projet
                JsonObject projet = JsonParser.parseString(content).getAsJsonObject();
                String name = projet.get("name").getAsString();

                // Créer le dossier
                File dossier = new File(dossierProject);
                dossier.mkdirs();

                // Empêche un utilisateur de naviguer dans les dossier du projet
                if (name.isBlank() || name.contains("/") || name.contains("\\") || name.contains("..")) {
                    throw new IllegalArgumentException("Nom de projet invalide");
                }

                // Enregistrer le projet dans un fichier
                File fichier = new File(dossier, name + ".json");

                // Ecriture du contenu
                try (FileOutputStream output = new FileOutputStream(fichier)) {
                    output.write(content.getBytes(StandardCharsets.UTF_8));
                }

                // Réponse

                Response resultat = new Response(
                        201,
                        null,
                        false,
                        "Projet enregistré avec succès"
                );


                String response = gson.toJson(resultat);


                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(201, 0);
                try (var writer = new OutputStreamWriter(exchange.getResponseBody(), StandardCharsets.UTF_8)) {writer.write(response);}

            } catch (Exception e) {
                Response resultat = new Response(
                        500,
                        "Erreur lors de la sauvegarde du projet",
                        true,
                        null
                );

                String response = gson.toJson(resultat);
                exchange.getResponseHeaders().set(
                    "Content-Type",
                    "application/json; charset=UTF-8"
                );
                exchange.sendResponseHeaders(500, 0);
                try (var writer = new OutputStreamWriter(exchange.getResponseBody(), StandardCharsets.UTF_8)) {writer.write(response);  }
            } finally {
                exchange.close();
            }
        });

        // endpoint permettant de compiler un projet
        server.createContext("/compile", exchange -> {
            if (!accepterRequete(exchange, "POST")) return;
            try {
                // Lire le JSON reçu
                String content = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                // Le frontend envoie directement le tableau de blueprints
                JsonArray blueprints = JsonParser.parseString(content).getAsJsonArray();

                // Parcourir tous les blueprints
                for (JsonElement element : blueprints) {
                    JsonObject blueprint = element.getAsJsonObject();

                    // Récupérer les noeuds du blueprint
                    JsonArray noeuds = blueprint.getAsJsonArray("noeuds");

                    if (noeuds == null || noeuds.isEmpty()) {
                        throw new Exception("Le blueprint " + blueprint.get("name").getAsString() + " ne contient aucun noeud");
                    }
                }

                new Compilation(blueprints).ecrireCode();

                // Compilation réussie
                Response resultat = new Response(
                        200,
                        "Compilation réussie",
                        false,
                        "Compilation réussie"
                );

                String response = gson.toJson(resultat);
                byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, bytes.length);
                exchange.getResponseBody().write(bytes);

            } catch (Exception e) {
                e.printStackTrace();
                Response resultat = new Response(
                        500,
                        e.getMessage() != null ? e.getMessage() : "Echec de la compilation",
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

        // Swagger pour doccumenter les endpoints du serveur

        server.createContext("/swagger", exchange -> {
            byte[] contenu = Files.readAllBytes(Path.of("swagger.html"));

            exchange.getResponseHeaders().set(
                    "Content-Type", "text/html; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, contenu.length);
            exchange.getResponseBody().write(contenu);
            exchange.close();
        });

        server.createContext("/openapi.yaml", exchange -> {
            try {
                byte[] contenu = Files.readAllBytes(Path.of("openapi.yaml"));

                exchange.getResponseHeaders().set(
                        "Content-Type", "application/yaml; charset=UTF-8"
                );

                exchange.sendResponseHeaders(200, contenu.length);
                exchange.getResponseBody().write(contenu);

            } catch (IOException e) {
                e.printStackTrace();
                exchange.sendResponseHeaders(500, -1);

            } finally {
                exchange.close();
            }
        });


        server.start();
    }
}
