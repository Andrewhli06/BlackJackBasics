package model;

import java.util.ArrayList;

public class Player {
    private String name;
    private ArrayList<Chip> bankroll;
    private int hitCount;
    private int standCount;
    private int totalDeposited;
    private int totalWithdrawn;
    private Double totalEarnings;
    private String stance;

    // EFFECTS: constructs a player with given name, and bankroll with chips appropriate to amount
    //          no hitCount, standCount, or associated statistics
    public Player(String name, int amount) {
        this.name = name;
    }

    // getter
    public ArrayList<Chip> getBankroll() {
        return null;
    }

    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: adds amount (in chips) to bankroll
    public void deposit(int amount) {
        // STUB
    }

    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: removes amount (in chips) from bankroll
    public void withdraw(int amount) {
        // STUB
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void hit() {
        // STUB
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void stand() {
        // STUB
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void reset() {
        // STUB
    }
}
