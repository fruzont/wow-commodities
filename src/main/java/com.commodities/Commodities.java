import com.fasterxml.jackson.databind.ObjectMapper;
import model.*;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class Commodities {
    public static void main(String[] args) {
        try {
            BlizzardRestClient blizzardRestClient = new BlizzardRestClient();
            CommoditiesResponse response = blizzardRestClient.fetchCommodities();
            //CommoditiesResponse response = getMockCommodities();
            HashMap<Long, List<Auction>> items = buildItemsMap(response);

            ArrayList<ItemResult> itemResultList = findCheapestItems(items);
            ArrayList<ItemResult> topTenItemResults = filterTopTenCheapestItems(itemResultList);
            setItemNames(topTenItemResults);
            printListOfItems(topTenItemResults);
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

    private static ArrayList<ItemResult> findCheapestItems(HashMap<Long, List<Auction>> items) {
        ItemResult itemResult;
        ArrayList<ItemResult> itemsListResult = new ArrayList<>();

        Set<Long> keys = items.keySet();
        for (long key : keys) { //go through each commodity item on the auction house
            List<Auction> itemAuctions = items.get(key); //the list of auctions for the item we are looking at
            long itemTotalQuantity = 0;
            long itemTotalPrice = 0;

            for (Auction itemAuction : itemAuctions) { //go through each item's auctions
                itemTotalQuantity += itemAuction.getQuantity();
                itemTotalPrice += itemAuction.getQuantity() * itemAuction.getUnitPrice(); //add its price to the total sum
            }
            itemResult = new ItemResult(
                    key,
                    itemTotalQuantity,
                    itemTotalPrice
            );
            itemsListResult.add(itemResult);
        }
        return itemsListResult;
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

    private static ArrayList<ItemResult> filterTopTenCheapestItems(ArrayList<ItemResult> itemsListResult) {
        Comparator<ItemResult> totalPriceComparator = (o1, o2) -> Long.compare(o1.getTotalPrice(), o2.getTotalPrice());
        itemsListResult.sort(totalPriceComparator);
        ArrayList<ItemResult> topTenItemResults = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            topTenItemResults.add(itemsListResult.get(i));
        }
        return topTenItemResults;
    }

    private static void printListOfItems(ArrayList<ItemResult> itemsListResult) {
        for (ItemResult currentItem : itemsListResult) {
            int number = itemsListResult.indexOf(currentItem) + 1;
            System.out.println("#" + number + " " + currentItem);
        }
    }

    private static void setItemNames(ArrayList<ItemResult> topTenItemResults) throws IOException {
        BlizzardRestClient blizzardRestClient = new BlizzardRestClient();
        for (ItemResult currentItem : topTenItemResults) {
            if (currentItem.getId() != 195359) {
                String itemName = blizzardRestClient.fetchItemName(currentItem);
                currentItem.setName(itemName);
            }
        }
    }
}