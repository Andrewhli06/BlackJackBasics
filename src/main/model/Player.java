package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Dictionary;
import java.util.HashMap;

public class Player {
    private String name;
    private ArrayList<Chip> bankroll;
    private HashMap<String, Integer> chipStacks;
    private int hitCount;
    private int standCount;
    private int totalDeposited;
    private int totalWithdrawn;
    private int totalEarnings;
    private String stance;
    private ArrayList<Card> hand;

    // EFFECTS: constructs a player with given name, bankroll, and chipStacks with chips appropriate to amount
    //          no hitCount, standCount, or associated statistics
    //          empty hand
    //          idle stance
    public Player(String name, int amount) {
        this.name = name;
        hitCount = 0;
        standCount = 0;
        totalDeposited += amount;
        deposit(amount);
        totalWithdrawn = 0;
        totalEarnings = 0;
        stance = "idle";
        hand = new ArrayList<Card>();
    }

    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: adds amount (in chips) to bankroll
    public void deposit(int amount) {
        ArrayList<Integer> possibleValues = new ArrayList<Integer>();
        Collections.addAll(possibleValues, 1000, 500, 100, 25, 5, 1);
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
    public void addToChipStacks(ArrayList<Chip> chips) {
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

    // getter
    public ArrayList<Integer> getBankroll() {
        return null;
    }

    // getter
    public HashMap<String, Integer> getChipStacks() {
        return null;
    }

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
    public int getTotalEarnings() {
        return 0;
    }

    // getter
    public ArrayList<Card> getHand() {
        return null;
    }

    // getter
    public String getStance() {
        return "";
    }

    //getter
    public String getName() {
        return "";
    }
}
