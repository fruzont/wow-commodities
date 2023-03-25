package model;

public class CheapestItem {
    private String name;
    private final long id;
    private final long quantity;
    private final long totalPrice;

    public CheapestItem(long id, long quantity, long totalPrice) {
        this.id = id;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String toString() {
        Price price = new Price(totalPrice);
        return "The cheapest item you can buy is \"" + name + "\".\nQuantity: " + quantity + "\nTotal Price: " + price;
    }
}
