import com.fasterxml.jackson.databind.ObjectMapper;
import model.*;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class Commodities {
    public static void main(String[] args) {
        try {
            BlizzardRestClient blizzardRestClient = new BlizzardRestClient();
            //CommoditiesResponse response = blizzardRestClient.fetchCommodities();
            CommoditiesResponse response = getMockCommodities();
            HashMap<Long, List<Auction>> items = buildItemsMap(response);

            ArrayList<CheapestItem> cheapestItemList = findCheapestItems(items);
            blizzardRestClient.setCheapestItemNames(cheapestItemList);
            System.out.println(cheapestItemList);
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

    private static ArrayList<CheapestItem> findCheapestItems(HashMap<Long, List<Auction>> items) {
        long cheapestTotalPrice = Long.MAX_VALUE;
        CheapestItem cheapestItem = null;
        ArrayList<CheapestItem> cheapestItemsList= new ArrayList<>();

        Set<Long> keys = items.keySet();
        for (long key : keys) { //go through each commodity item on the auction house
            List<Auction> itemAuctions = items.get(key); //the list of auctions for the item we are looking at
            long itemTotalQuantity = 0;
            long itemTotalPrice = 0;

            for (Auction itemAuction : itemAuctions) { //go through each item's auctions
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
                cheapestItemsList.add(cheapestItem);
            }
        }
        return cheapestItemsList;
    }

    private static CommoditiesResponse getMockCommodities() {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(new File("commodities.json"), CommoditiesResponse.class);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    private static List<CheapestItem> sortListOfCheapestItems(ArrayList<CheapestItem> cheapestItemsList) {
        Comparator<CheapestItem> totalPriceComparator = new Comparator<CheapestItem>() {
            @Override
            public int compare(CheapestItem o1, CheapestItem o2) {
                return Long.compare(o1.getTotalPrice(), o2.getTotalPrice());
            }
        };
        cheapestItemsList.sort(totalPriceComparator);
        return cheapestItemsList;
    }
}