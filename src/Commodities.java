import model.Auction;
import model.CheapestItem;
import model.CommoditiesResponse;
import model.Item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import static model.ApiCommunication.getCommodities;
import static model.ApiCommunication.setItemName;

public class Commodities {

    static final String API_URL = "https://eu.api.blizzard.com/data/wow/auctions/commodities?namespace=dynamic-eu&locale=en_US&access_token=EUlHqbp1xTiBVNQCCqzFYbf369hWhDhtqb";

    public static void main(String[] args) {
        try {
            CommoditiesResponse response = getCommodities();
            HashMap<Long, List<Auction>> items = buildItemsMap(response);
            CheapestItem cheapestItem = findCheapestItem(items);
            setItemName(cheapestItem);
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