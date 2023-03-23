package model;

public class CheapestItem {
    private String name;
    private long id;
    private long quantity;
    private long totalPrice;

    public CheapestItem(long id, long quantity, long totalPrice) {
        this.id = id;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(long totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String toString() {
        Price price = new Price();
        return "The cheapest item you can buy is \"" + name + "\".\nQuantity: " + quantity + "\nTotal Price: " + price.calcPrice((int) totalPrice);
    }
}
