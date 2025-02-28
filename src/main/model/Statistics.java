package model;

import java.util.ArrayList;

public class Statistics {
    private int hitCount;
    private int standCount;
    private int totalDeposited;
    private int totalWithdrawn;
    private int totalEarnings;
    private ArrayList<Integer> betSizes;
    private StringBuilder statistics;

    // EFFECTS: creates empty player statistics
    public Statistics() {
        statistics = new StringBuilder();
        statistics.append("Here are your statistics:\n");
        statistics.append("Times you've hit: " + hitCount + "\t");
        statistics.append("Times you've stood: " + standCount + "\t");
        statistics.append("Amount you've deposited: " + totalDeposited + "\t");
        statistics.append("Amount you've withdrawn: " + totalWithdrawn + "\t");
        statistics.append("Amount you've earned: coming soon!");
        hitCount = 0;
        standCount = 0;
        totalDeposited = 0;
        totalWithdrawn = 0;
        totalEarnings = 0;
    }

    // MODIFIES: this
    // EFFECTS: adds 1 to hitCount
    public void addtoHitCount() {
        hitCount++;
    }

    // MODIFIES: this
    // EFFECTS: adds 1 to standCount
    public void addtoStandCount() {
        standCount++;
    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalDeposited
    public void addtoTotalDeposited(int amount) {
        totalDeposited += amount;
    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalWithdrawn
    public void addtoTotalWithdrawn(int amount) {
        totalWithdrawn += amount;
    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalEarnings
    // private void addtoTotalEarnings(int amount) {

    // }

    // getter
    // MODIFIES: this
    // EFFECTS: prints out a list of all player statistics
    public void printStatistics() {
        System.out.println(statistics.toString());
    }

    // getter
    public String getStatistics() {
        return statistics.toString();
    }

    // getter
    public int getHitCount() {
        return hitCount;
    }

    // getter
    public int getStandCount() {
        return standCount;
    }

    // getter
    public int getTotalDeposited() {
        return totalDeposited;
    }

    // getter
    public int getTotalWithdrawn() {
        return totalWithdrawn;
    }   

    // getter
    // public int getTotalEarnings() {
    //     return 0;
    // }
}
