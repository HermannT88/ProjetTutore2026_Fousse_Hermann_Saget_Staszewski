package HttpServer;

import HTTPServer.HttpServerManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class TestServer {

    private static final String BASE_URL = "http://localhost:5457";
    private static final Path DOSSIER_PROJETS = Path.of("projets");

    private static HttpClient client;
    private final Map<String, byte[]> projetsExistants = new HashMap<>();

    @BeforeAll
    static void demarrerServeur() throws IOException {
        HttpServerManager.start();
        client = HttpClient.newHttpClient();
    }

    @BeforeEach
    void preparerDossierProjets() throws IOException {
        projetsExistants.clear();
        if (Files.exists(DOSSIER_PROJETS)) {
            try (var fichiers = Files.list(DOSSIER_PROJETS)) {
                for (Path fichier : fichiers.toList()) {
                    if (Files.isRegularFile(fichier)) {
                        projetsExistants.put(fichier.getFileName().toString(), Files.readAllBytes(fichier));
                        Files.delete(fichier);
                    }
                }
            }
        }
    }

    @AfterEach
    void restaurerDossierProjets() throws IOException {
        if (Files.exists(DOSSIER_PROJETS)) {
            try (var fichiers = Files.list(DOSSIER_PROJETS)) {
                for (Path fichier : fichiers.toList()) {
                    if (Files.isRegularFile(fichier)) {
                        Files.delete(fichier);
                    }
                }
            }
        }
        if (!projetsExistants.isEmpty()) {
            Files.createDirectories(DOSSIER_PROJETS);
            for (var entry : projetsExistants.entrySet()) {
                Files.write(DOSSIER_PROJETS.resolve(entry.getKey()), entry.getValue());
            }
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
