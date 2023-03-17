package model;

public class FinalResult {
    private long itemId;
    private long quantity;
    private long totalPrice;

    public FinalResult(long itemId, long quantity, long totalPrice) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public long getItemId() {
        return itemId;
    }

    public void setItemId(long itemId) {
        this.itemId = itemId;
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
        return "The cheapest item you can buy is " + itemId + ".\nQuantity: " + quantity + "\nTotal Price: " + price.calcPrice(totalPrice);
    }
}
