package com.leong.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class IGDBService {

    @Value("${twitch.client-id:}")
    private String clientID;

    @Value("${twitch.client-secret:}")
    private String clientSecret;

    private String accessToken;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void authenticate() throws IOException, InterruptedException {
     String authURL = String.format("https://id.twitch.tv/oauth2/token?client_id=%s&client_secret=%s&grant_type=client_credentials", clientID, clientSecret);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(authURL))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        JsonNode node = objectMapper.readTree(response.body());
        this.accessToken = node.get("access_token").asText();
    }

    public Integer getCompetionTime(String gameTitle) {
        if (clientID == null || clientID.isEmpty() || clientSecret == null || clientSecret.isEmpty()) {
            System.err.println("IGDB Credentials missing in application properties!");
            return null;
        }

        try {
            if (accessToken == null) authenticate();

            // Step 1: Find the Game ID from the title
            // We use = instead of search for more precision if possible, or keep search but ensure we get the ID
            String gameQuery = "fields id; search \"" + gameTitle + "\"; limit 1;";
            HttpRequest gameRequest = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.igdb.com/v4/games"))
                    .header("Client-ID", clientID)
                    .header("Authorization", "Bearer " + accessToken)
                    .header("Accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(gameQuery))
                    .build();

            HttpResponse<String> gameResponse = httpClient.send(gameRequest, HttpResponse.BodyHandlers.ofString());
            JsonNode gameRoot = objectMapper.readTree(gameResponse.body());

            if (gameRoot.isArray() && !gameRoot.isEmpty() && gameRoot.get(0).has("id")) {
                long igdbGameId = gameRoot.get(0).get("id").asLong();

                // Step 2: Use the Game ID to query the game_time_to_beats endpoint
                String ttbQuery = "fields normally; where game_id = " + igdbGameId + ";";
                HttpRequest ttbRequest = HttpRequest.newBuilder()
                        .uri(URI.create("https://api.igdb.com/v4/game_time_to_beats"))
                        .header("Client-ID", clientID)
                        .header("Authorization", "Bearer " + accessToken)
                        .header("Accept", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(ttbQuery))
                        .build();

                HttpResponse<String> ttbResponse = httpClient.send(ttbRequest, HttpResponse.BodyHandlers.ofString());
                JsonNode ttbRoot = objectMapper.readTree(ttbResponse.body());

                if (ttbRoot.isArray() && !ttbRoot.isEmpty()) {
                    JsonNode ttbNode = ttbRoot.get(0);
                    if (ttbNode.has("normally")) {
                        int seconds = ttbNode.get("normally").asInt();
                        // If the API returns 0 or null, return null
                        return (seconds > 0) ? (seconds / 3600) : null;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            System.err.println("Error fetching data from IGDB: " + e.getMessage());
            return null;
        }
    }

    public String getGenre(String gameTitle) {
        try {
            if (accessToken == null) authenticate();

            // Step 1: Find the Game ID from the title
            // We use = instead of search for more precision if possible, or keep search but ensure we get the ID
            String gameQuery = "fields id; search \"" + gameTitle + "\"; limit 1;";
            HttpRequest gameRequest = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.igdb.com/v4/games"))
                    .header("Client-ID", clientID)
                    .header("Authorization", "Bearer " + accessToken)
                    .header("Accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(gameQuery))
                    .build();

            HttpResponse<String> gameResponse = httpClient.send(gameRequest, HttpResponse.BodyHandlers.ofString());
            JsonNode gameRoot = objectMapper.readTree(gameResponse.body());

            if(gameRoot.isArray() && !gameRoot.isEmpty() && gameRoot.get(0).has("id")) {
                long igdbGameId = gameRoot.get(0).get("id").asLong();

                String ttbQuery = "fields name; where game_id = " + igdbGameId + ";";
                HttpRequest ttbRequest = HttpRequest.newBuilder()
                        .uri(URI.create("https://api.igdb.com/v4/genres"))
                        .header("Client-ID", clientID)
                        .header("Authorization", "Bearer " + accessToken)
                        .header("Accept", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(ttbQuery))
                        .build();

                HttpResponse<String> ttbResponse = httpClient.send(ttbRequest, HttpResponse.BodyHandlers.ofString());
                JsonNode ttbRoot = objectMapper.readTree(ttbResponse.body());

                if(ttbRoot.isArray() && !ttbRoot.isEmpty()) {
                    return ttbRoot.get(0).get("name").asText();
                }



            }


            return null;
        } catch (Exception e) {
            System.err.println("Error fetching data from IGDB: " + e.getMessage());
            return null;


        }
    }
}
