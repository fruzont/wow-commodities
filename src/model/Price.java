package model;

public class Price {


    private int gold;
    private int silver;
    private int copper;

    public Price(int gold, int silver, int copper) {
        this.gold = gold;
        this.silver = silver;
        this.copper = copper;
    }

    public Price() {

    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    public int getSilver() {
        return silver;
    }

    public void setSilver(int silver) {
        this.silver = silver;
    }

    public int getCopper() {
        return copper;
    }

    public void setCopper(int copper) {
        this.copper = copper;
    }

    public String toString() {
        return gold + " gold, " + silver + " silver, " + copper + " copper";
    }

    public Price calcPrice(long copperPrice) {
        int gold = 0;
        int silver = 0;
        int copper = 0;

        while (copperPrice != 0) {
            if (copperPrice >= 10000) {
                gold++;
                copperPrice -= 10000;
            } else if (copperPrice >= 100) {
                silver++;
                copperPrice -= 100;
            } else {
                copper = (int) copperPrice;
                copperPrice = 0;
            }
        }

        return new Price(gold, silver, copper);
    }
}
