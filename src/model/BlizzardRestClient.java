package model;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class BlizzardRestClient {
    ObjectMapper objectMapper = new ObjectMapper();
    String token = "EUDYFvVJwX6WZppRvRuPZcs8tqqhA8OBHv";

    public CommoditiesResponse fetchCommodities() throws IOException {
        final String API_URL = String.format("https://eu.api.blizzard.com/data/wow/auctions/commodities?namespace=dynamic-eu&locale=en_US&access_token=%s", token);
        URL url = new URL(API_URL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET"); //todo read about request methods

        CommoditiesResponse response = objectMapper.readValue(connection.getInputStream(), CommoditiesResponse.class);
        connection.disconnect();

        return response;
    }

    public String fetchItemName(CheapestItem cheapestItem) throws IOException {
            String itemApi = String.format("https://eu.api.blizzard.com/data/wow/item/%d?namespace=static-eu&locale=en_US&access_token=%s", cheapestItem.getId(), token);
            URL itemUrl = new URL(itemApi); //todo read about url components
            HttpURLConnection itemConnection = (HttpURLConnection) itemUrl.openConnection();

            ItemResponse itemResponse = objectMapper.readValue(itemConnection.getInputStream(), ItemResponse.class);
            return itemResponse.getName();
    }
}
