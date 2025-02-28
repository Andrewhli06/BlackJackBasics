package model;

import java.util.ArrayList;

public class Statistics {
    private int hitCount;
    private int standCount;
    private int totalDeposited;
    private int totalWithdrawn;
    private int totalEarnings;
    private ArrayList<Integer> betSizes;

    // EFFECTS: creates empty player statistics
    public Statistics() {
        hitCount = 0;
        standCount = 0;
        totalDeposited = 0;
        totalWithdrawn = 0;
        totalEarnings = 0;
    }

    // MODIFIES: this
    // EFFECTS: adds 1 to hitCount
    public void addtoHitCount() {

    }

    // MODIFIES: this
    // EFFECTS: adds 1 to standCount
    public void addtoStandCount() {

    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalDeposited
    public void addtoTotalDeposited(int amount) {

    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalWithdrawn
    public void addtoTotalWithdrawn(int amount) {

    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalEarnings
    // private void addtoTotalEarnings(int amount) {

    // }

    // getter
    public int getHitCount() {
        return 0;
    }

    // getter
    public int getStandCount() {
        return 0;
    }

    // getter
    public int getTotalDeposited() {
        return 0;
    }

    // getter
    public int getTotalWithdrawn() {
        return 0;
    }   

    // getter
    // public int getTotalEarnings() {
    //     return 0;
    // }
}
