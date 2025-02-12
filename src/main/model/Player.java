package model;

import java.util.ArrayList;

public class Player {
    private String name;
    private ArrayList<Chip> bankroll;
    private int hitCount;
    private int standCount;
    private Double totalDeposited;
    private Double totalWithdrawn;
    private Double totalEarnings;

    // EFFECTS: constructs a player with given name
    //          no hitCount, standCount, or associated statistics
    public Player(String name) {
        this.name = name;
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public ArrayList<Chip> getBankroll() {
        return null;
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void deposit() {
        // STUB
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void withdraw() {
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
}
