    package HTTPServer;

    import CompilationPackage.Compilation;
    import com.google.gson.*;
    import com.sun.net.httpserver.HttpExchange;
    import com.sun.net.httpserver.HttpServer;


    import java.io.*;
    import java.net.InetSocketAddress;
    import java.nio.charset.StandardCharsets;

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
         * Méthode qui va lancer le serveur http, elle dispose de tous les handpoints
         * @throws IOException
         */
        public static void start() throws IOException {

            HttpServer server = HttpServer.create(new InetSocketAddress(5457), 0);

            // Handpoint permettant la récupération de tous les projets de l'utilisateur
            server.createContext("/projects", exchange -> {

                if (!accepterRequete(exchange, "GET")) return;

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

            // Handpoint permettant de sauvegarder un projet
            server.createContext("/save", exchange -> {
                if (!accepterRequete(exchange, "POST")) return;
                try {
                    // Lire le JSON reçu
                    String content = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);

                    // Récupérer le nom du projet
                    JsonObject projet = JsonParser.parseString(content).getAsJsonObject();
                    String name = projet.get("name").getAsString();

                    // Créer le dossier
                    File dossier = new File("projets");
                    dossier.mkdirs();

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
                    exchange.sendResponseHeaders(500, 0);
                    try (var writer = new OutputStreamWriter(exchange.getResponseBody(), StandardCharsets.UTF_8)) {writer.write(response);  }
                } finally {
                    exchange.close();
                }
            });

            // Handpoint permettant de compiler un projet
            server.createContext("/compile", exchange -> {
                if (!accepterRequete(exchange, "POST")) return;

                try {
                    // Lire le JSON reçu
                    String content = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                    JsonObject request = JsonParser.parseString(content).getAsJsonObject();
                    JsonObject project = request.getAsJsonObject("project");

                    // Récupérer les blueprints
                    JsonArray blueprints = project.getAsJsonArray("blueprints");

                    // Parcourir tous les blueprints
                    for (JsonElement element : blueprints) {

                        JsonObject blueprint = element.getAsJsonObject();

                        // Récupérer les noeuds du blueprint
                        JsonArray noeuds = blueprint.getAsJsonArray("noeuds");

                        if (noeuds == null || noeuds.isEmpty()) {
                            throw new Exception("Le blueprint " + blueprint.get("name").getAsString() + " ne contient aucun noeud");
                        }

                        // Compiler le blueprint
                        Compilation compilation = new Compilation(noeuds);
                        compilation.ecrireCode();
                    }

                    // Compilation réussie
                    Response resultat = new Response(
                            200,
                            null,
                            false,
                            "Compilation réussie"
                    );

                    String response = gson.toJson(resultat);
                    exchange.sendResponseHeaders(500, 0);
                    try (var writer = new OutputStreamWriter(exchange.getResponseBody(), StandardCharsets.UTF_8)) {writer.write(response);  }

                }catch (Exception e){
                    exchange.sendResponseHeaders(404, -1);

                    Response resultat = new Response(
                            501,
                            "Echec de la compilation",
                            true,
                            null

                    );

                    String response = gson.toJson(resultat);
                    exchange.sendResponseHeaders(500, 0);
                    try (var writer = new OutputStreamWriter(exchange.getResponseBody(), StandardCharsets.UTF_8)) {writer.write(response);  }

                }finally {
                    exchange.close();
                }

            });

            server.start();
        }
    }