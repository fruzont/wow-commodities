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

    public Price calcPrice(int copperPrice) {
        int gold = 0;
        int silver = 0;
        int copper = 0;

        gold = copperPrice / 10000;
        int remainingCopper = copperPrice - gold * 10000;

        silver = remainingCopper / 100;
        remainingCopper -= silver * 100;

        copper = remainingCopper;

        return new Price(gold, silver, copper);
    }
}
