package model;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Base64;

public class BlizzardRestClient {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String token;

    public BlizzardRestClient() {
        try {
            this.token = getAccessToken();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public CommoditiesResponse fetchCommodities() throws IOException {
        final String API_URL = String.format("https://eu.api.blizzard.com/data/wow/auctions/commodities?namespace=dynamic-eu&locale=en_US&access_token=%s", token);
        URL url = new URL(API_URL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET"); //todo read about request methods

        CommoditiesResponse response = objectMapper.readValue(connection.getInputStream(), CommoditiesResponse.class);
        connection.disconnect();

        return response;
    }

    public void setCheapestItemNames(ArrayList<CheapestItem> cheapestItemsList) throws IOException {
        for (CheapestItem currentCheapestItem : cheapestItemsList) {
            long id = currentCheapestItem.getId();
            String itemApi = String.format("https://eu.api.blizzard.com/data/wow/item/%d?namespace=static-eu&locale=en_US&access_token=%s", id, token);
            URL itemUrl = new URL(itemApi); //todo read about url components
            HttpURLConnection itemConnection = (HttpURLConnection) itemUrl.openConnection();
            ItemResponse itemResponse = objectMapper.readValue(itemConnection.getInputStream(), ItemResponse.class);
            currentCheapestItem.setName(itemResponse.getName());
        }
    }

    public String getAccessToken() throws IOException, InterruptedException {
        String clientId = "";
        String clientSecret = "";

        String authString = clientId + ":" + clientSecret;
        String base64AuthString = Base64.getEncoder().encodeToString(authString.getBytes());

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://eu.battle.net/oauth/token"))
                .header("Authorization", "Basic " + base64AuthString)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString("grant_type=client_credentials"))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body()
                .split(",")[0]
                .split(":")[1]
                .replaceAll("\"", "");
    }
}
