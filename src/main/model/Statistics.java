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
    private void addtoHitCount() {

    }

    // MODIFIES: this
    // EFFECTS: adds 1 to standCount
    private void addtoStandCount() {

    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalDeposited
    private void addtoTotalDeposited(int amount) {

    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalWithdrawn
    private void addtoTotalWithdrawn(int amount) {

    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalEarnings
    // private void addtoTotalEarnings(int amount) {

    // }

    // getter
    private int getHitCount() {
        return 0;
    }

    // getter
    private int getStandCount() {
        return 0;
    }

    // getter
    private int getTotalDeposited() {
        return 0;
    }

    // getter
    private int getTotalWithdrawn() {
        return 0;
    }   

    // getter
    // private int getTotalEarnings() {
    //     return 0;
    // }
}
