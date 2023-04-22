package com.commodities.model;

public class Price {

    private final long gold;
    private final long silver;
    private final long copper;

    public Price(long copperPrice) {
        gold = copperPrice / 10000;
        long remainingCopper = copperPrice % 10000;

        silver = remainingCopper / 100;
        copper = remainingCopper % 100;
    }

    public String toString() {
        return gold + " gold, " + silver + " silver, " + copper + " copper";
    }

}
