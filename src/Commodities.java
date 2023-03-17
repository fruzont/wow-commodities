import com.fasterxml.jackson.databind.ObjectMapper;
import model.Auction;
import model.CommoditiesResponse;
import model.FinalResult;
import model.Item;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class Commodities {

    static final String API_URL = "https://eu.api.blizzard.com/data/wow/auctions/commodities?namespace=dynamic-eu&locale=en_US&access_token=EUrXvei73v4wJfSLd1kHC2Yr2KoekOIIJU";


    public static void main(String[] args) {
        try {
            // Construct the API URL
            URL url = new URL(API_URL);

            // Create a connection to the API URL
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET"); //todo read about request methods

            ObjectMapper objectMapper = new ObjectMapper();
            // Parse the response JSON data into a Java object using the Jackson API
            CommoditiesResponse response = objectMapper.readValue(connection.getInputStream(), CommoditiesResponse.class);

            List<Auction> auctions = response.getAuctions();
            HashMap<Long, List<Object>> items = new HashMap<>();

            //sort each item into a hashmap
            for (Auction auction : auctions) {
                Item currentItem = auction.getItem();
                if (!items.containsKey(currentItem.getId())) {
                    items.put(currentItem.getId(), new ArrayList<>());
                }
                items.get(currentItem.getId()).add(auction);
            }

            long cheapestTotalPrice = Long.MAX_VALUE;

            Set<Long> keys = items.keySet();
            FinalResult finalResult = null;

            for (long key : keys) { //go through each commodity item on the auction house
                List<Object> itemAuctions = items.get(key); //the list of auctions for the item we are looking at
                long itemTotalQuantity = 0;
                long itemTotalPrice = 0;

                Auction currentAuction = new Auction();
                for (int value = 0; value < itemAuctions.size(); value++) { //go through each item's auctions
                    currentAuction = (Auction) itemAuctions.get(value); //a particular auction of the item we are looking at
                    itemTotalQuantity += currentAuction.getQuantity();
                    itemTotalPrice += currentAuction.getQuantity() * currentAuction.getUnitPrice(); //add its price to the total sum
                }
                if (itemTotalPrice < cheapestTotalPrice) {
                    cheapestTotalPrice = itemTotalPrice;
                    Item currentItem = currentAuction.getItem();
                    finalResult = new FinalResult(
                            currentItem.getId(),
                            itemTotalQuantity,
                            itemTotalPrice
                    );
                }
            }
            System.out.println(finalResult);

            // Close the connection
            connection.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}