package HttpServer;

import HTTPServer.HttpServerManager;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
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
}
