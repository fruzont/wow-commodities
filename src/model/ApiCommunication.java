package model;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiCommunication {
    public static CommoditiesResponse getCommodities() throws IOException {
        final String API_URL = "https://eu.api.blizzard.com/data/wow/auctions/commodities?namespace=dynamic-eu&locale=en_US&access_token=EUlHqbp1xTiBVNQCCqzFYbf369hWhDhtqb";
        URL url = new URL(API_URL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET"); //todo read about request methods

        ObjectMapper objectMapper = new ObjectMapper();
        CommoditiesResponse response = objectMapper.readValue(connection.getInputStream(), CommoditiesResponse.class);
        connection.disconnect();

        return response;
    }
    public static CheapestItem setItemName(CheapestItem cheapestItem) throws IOException {
            String itemApi = String.format("https://us.api.blizzard.com/data/wow/item/%d?namespace=static-us&locale=en_US&access_token=EUlHqbp1xTiBVNQCCqzFYbf369hWhDhtqb", cheapestItem.getId());
            URL itemUrl = new URL(itemApi); //todo read about url components
            HttpURLConnection itemConnection = (HttpURLConnection) itemUrl.openConnection();

            ObjectMapper objectMapper = new ObjectMapper();
            ItemResponse itemResponse = objectMapper.readValue(itemConnection.getInputStream(), ItemResponse.class);
            cheapestItem.setName(itemResponse.getName());
            return cheapestItem;
    }
}
