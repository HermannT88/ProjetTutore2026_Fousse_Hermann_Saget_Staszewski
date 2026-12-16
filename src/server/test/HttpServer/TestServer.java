package HttpServer;

import HTTPServer.HttpServerManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class TestServer {

    private static final String BASE_URL = "http://localhost:5457";

    @TempDir
    static Path tempDir;

    private static Path dossierProjetsTemp;
    private static HttpClient client;

    @BeforeAll
    static void demarrerServeur() throws IOException {
        dossierProjetsTemp = tempDir.resolve("projets");
        HttpServerManager.start(dossierProjetsTemp.toString());
        client = HttpClient.newHttpClient();
    }

    @BeforeEach
    void viderDossierTemp() throws IOException {
        if (Files.exists(dossierProjetsTemp)) {
            try (var fichiers = Files.list(dossierProjetsTemp)) {
                for (Path fichier : fichiers.toList()) {
                    Files.deleteIfExists(fichier);
                }
            }
            Files.deleteIfExists(dossierProjetsTemp);
        }
    }

    private HttpResponse<String> envoyerGet(String route) throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + route))
                .GET()
                .build();
        return client.send(req, HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> envoyerPost(String route, String jsonBody) throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + route))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();
        return client.send(req, HttpResponse.BodyHandlers.ofString());
    }

    @Test
    public void test1_GetProjects_dossierInexistantOuVide() throws Exception {
        HttpResponse<String> res = envoyerGet("/projects");

        assertEquals(200, res.statusCode());
        JsonObject body = JsonParser.parseString(res.body()).getAsJsonObject();
        assertFalse(body.get("error").getAsBoolean());
        assertEquals(0, body.getAsJsonArray("content").size());
    }

    @Test
    public void test2_GetProjects_blueprintsCorrespondentAuBonProjet() throws Exception {
        String projetA = """
            {
              "name": "ProjetAlpha",
              "blueprints": [{ "name": "bpAlpha", "noeuds": [] }]
            }
            """;
        String projetB = """
            {
              "name": "ProjetBeta",
              "blueprints": [{ "name": "bpBeta", "noeuds": [] }]
            }
            """;

        envoyerPost("/save", projetA);
        envoyerPost("/save", projetB);

        HttpResponse<String> res = envoyerGet("/projects");

        assertEquals(200, res.statusCode());
        JsonArray projects = JsonParser.parseString(res.body())
                .getAsJsonObject()
                .getAsJsonArray("content");

        assertEquals(2, projects.size());
        for (JsonElement elem : projects) {
            JsonObject projet = elem.getAsJsonObject();
            String nomProjet = projet.get("name").getAsString();
            String nomBlueprint = projet.getAsJsonArray("blueprints")
                    .get(0).getAsJsonObject()
                    .get("name").getAsString();

            if (nomProjet.equals("ProjetAlpha")) {
                assertEquals("bpAlpha", nomBlueprint);
            } else if (nomProjet.equals("ProjetBeta")) {
                assertEquals("bpBeta", nomBlueprint);
            }
        }
    }

    @Test
    public void test3_Save_projetValide() throws Exception {
        String json = """
            {
              "name": "ProjetTest",
              "blueprints": []
            }
            """;

        HttpResponse<String> res = envoyerPost("/save", json);

        assertEquals(201, res.statusCode());
        assertTrue(Files.exists(dossierProjetsTemp.resolve("ProjetTest.json")));
    }

    @Test
    public void test4_Save_bonBlueprintAuBonEndroit() throws Exception {
        String json = """
            {
              "name": "ProjetBlueprint",
              "blueprints": [
                {
                  "name": "main",
                  "noeuds": [
                    { "id": "0", "type": "ON_START", "params": [], "return": [], "children": {} }
                  ]
                }
              ]
            }
            """;

        HttpResponse<String> res = envoyerPost("/save", json);

        assertEquals(201, res.statusCode());
        Path fichierAttendu = dossierProjetsTemp.resolve("ProjetBlueprint.json");
        assertTrue(Files.exists(fichierAttendu));

        JsonObject contenu = JsonParser.parseString(Files.readString(fichierAttendu)).getAsJsonObject();
        assertEquals("ProjetBlueprint", contenu.get("name").getAsString());
        assertEquals("main", contenu.getAsJsonArray("blueprints").get(0).getAsJsonObject().get("name").getAsString());
    }

    @Test
    public void test5_Save_jsonMauvais() throws Exception {
        HttpResponse<String> res = envoyerPost("/save", "{json invalide");

        assertEquals(500, res.statusCode());
        JsonObject body = JsonParser.parseString(res.body()).getAsJsonObject();
        assertTrue(body.get("error").getAsBoolean());
    }

    @Test
    public void test6_Compile_blueprintsValides() throws Exception {
        String json = """
            [
              {
                "name": "main",
                "noeuds": [
                  {
                    "id": "1",
                    "type": "DISPLAY_VALUE",
                    "params": [{ "name": "value", "type": "string", "value": "Test" }],
                    "return": [],
                    "children": {}
                  }
                ]
              }
            ]
            """;

        HttpResponse<String> res = envoyerPost("/compile", json);

        assertEquals(200, res.statusCode());
        JsonObject body = JsonParser.parseString(res.body()).getAsJsonObject();
        assertFalse(body.get("error").getAsBoolean());
        assertEquals("Compilation réussie", body.get("message").getAsString());
    }

    @Test
    public void test7_Compile_erreurCompilationNoeudInvalide() throws Exception {
        String json = """
            [
              {
                "name": "main",
                "noeuds": [
                  {
                    "id": "0",
                    "type": "ON_START",
                    "params": [],
                    "return": []
                  }
                ]
              }
            ]
            """;

        HttpResponse<String> res = envoyerPost("/compile", json);

        assertEquals(500, res.statusCode());
        JsonObject body = JsonParser.parseString(res.body()).getAsJsonObject();
        assertTrue(body.get("error").getAsBoolean());
        assertTrue(body.get("message").getAsString().contains("children"));
    }
}
