package com.commodities.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Auction {

    private long id;
    private Item item;
    private long quantity;

    @JsonProperty("unit_price")
    private long unitPrice;

    @JsonProperty("time_left")
    private String timeLeft;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }

    public long getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(long unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getTimeLeft() {
        return timeLeft;
    }

    public void setTimeLeft(String timeLeft) {
        this.timeLeft = timeLeft;
    }

    @Override
    public String toString() {
        return "Auction{" +
                "id=" + id +
                ", item=" + item +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", timeLeft='" + timeLeft + '\'' +
                '}';
    }
}