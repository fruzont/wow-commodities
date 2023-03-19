import com.fasterxml.jackson.databind.ObjectMapper;
import model.*;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class Commodities {

    static final String API_URL = "https://eu.api.blizzard.com/data/wow/auctions/commodities?namespace=dynamic-eu&locale=en_US&access_token=EUlHqbp1xTiBVNQCCqzFYbf369hWhDhtqb";

    public static void main(String[] args) {
        try {
            // Construct the API URL
            URL url = new URL(API_URL);//todo create a separate class for api communication
            // Create a connection to the API URL
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET"); //todo read about request methods

            ObjectMapper objectMapper = new ObjectMapper();
            // Parse the response JSON data into a Java object using the Jackson API
            CommoditiesResponse response = objectMapper.readValue(connection.getInputStream(), CommoditiesResponse.class);
            connection.disconnect();

            HashMap<Long, List<Auction>> items = buildItemsMap(response);
            CheapestItem cheapestItem = findCheapestItem(items);

            if (cheapestItem != null) {
                String itemApi = String.format("https://us.api.blizzard.com/data/wow/item/%d?namespace=static-us&locale=en_US&access_token=EUlHqbp1xTiBVNQCCqzFYbf369hWhDhtqb", cheapestItem.getId());
                URL itemUrl = new URL(itemApi); //todo read about url components
                HttpURLConnection itemConnection = (HttpURLConnection) itemUrl.openConnection();

                ItemResponse itemResponse = objectMapper.readValue(itemConnection.getInputStream(), ItemResponse.class);
                cheapestItem.setName(itemResponse.getName());
                itemConnection.disconnect();
            }
            System.out.println(cheapestItem);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private static HashMap<Long, List<Auction>> buildItemsMap(CommoditiesResponse response) {
        List<Auction> auctions = response.getAuctions();
        HashMap<Long, List<Auction>> items = new HashMap<>();

        //sort each item into a hashmap
        for (Auction auction : auctions) {
            Item currentItem = auction.getItem();
            if (!items.containsKey(currentItem.getId())) {
                items.put(currentItem.getId(), new ArrayList<>());
            }
            items.get(currentItem.getId()).add(auction);
        }
        return items;
    }

    private static CheapestItem findCheapestItem(HashMap<Long, List<Auction>> items) {
        long cheapestTotalPrice = Long.MAX_VALUE;
        Set<Long> keys = items.keySet();
        CheapestItem cheapestItem = null;

        for (long key : keys) { //go through each commodity item on the auction house
            List<Auction> itemAuctions = items.get(key); //the list of auctions for the item we are looking at
            long itemTotalQuantity = 0;
            long itemTotalPrice = 0;


            for (Auction itemAuction : itemAuctions) { //go through each item's auctions

                //a particular auction of the item we are looking at
                itemTotalQuantity += itemAuction.getQuantity();
                itemTotalPrice += itemAuction.getQuantity() * itemAuction.getUnitPrice(); //add its price to the total sum
            }
            if (itemTotalPrice < cheapestTotalPrice) {
                cheapestTotalPrice = itemTotalPrice;
                cheapestItem = new CheapestItem(
                        key,
                        itemTotalQuantity,
                        itemTotalPrice
                );
            }
        }
        return cheapestItem;
    }
}