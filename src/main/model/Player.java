package model;

import java.util.ArrayList;
import java.util.Collections;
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
    private int betSize;
    private int bankrollTotal;

    // EFFECTS: constructs a player with given name, bankroll, and chipStacks with
    // chips appropriate to amount
    // no hitCount, standCount, or associated statistics
    // empty hand
    // idle stance
    public Player(String name, int amount) {
        this.name = name;
        bankroll = new ArrayList<Chip>();
        chipStacks = new HashMap<String, Integer>();
        hitCount = 0;
        standCount = 0;
        totalDeposited = 0;
        bankrollTotal = 0;
        deposit(amount);
        totalWithdrawn = 0;
        totalEarnings = 0;
        stance = "idle";
        hand = new ArrayList<Card>();
        betSize = 0;
    }

    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: adds amount (in chips) to bankroll
    public void deposit(int amount) {
        ArrayList<Integer> possibleValues = new ArrayList<Integer>();
        Collections.addAll(possibleValues, 1000, 500, 100, 25, 5, 1);
        totalDeposited += amount;
        bankrollTotal += amount;
        for (int i = 0; i < possibleValues.size(); i++) {
            while (amount - possibleValues.get(i) > 0) {
                bankroll.add(new Chip(possibleValues.get(i)));
                addToChipStacks(new Chip(possibleValues.get(i)));
                amount -= possibleValues.get(i);
            }
        }
    }

    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: removes amount (in chips) from bankroll only if exact amount in
    // chips appears in bankroll
    // else prompts the user to split
    public void manualWithdraw(int amount) {
        ArrayList<Integer> possibleValues = new ArrayList<Integer>();
        Collections.addAll(possibleValues, 1000, 500, 100, 25, 5, 1);
        int originalAmount = amount;
        totalWithdrawn += amount;
        bankrollTotal -= amount;
        for (int i = possibleValues.size() - 1; i <= 0 ; i--) {
           if (amount - possibleValues.get(i) > 0) {
            bankroll.remove(i);
            amount -= possibleValues.get(i);
           }
        }
        if (amount != 0) {
            amount = originalAmount;
            // prompt user to split chip instead or cancel withdrawal
            System.out.println("Currently unable to split chips!");
        }
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void splitChip(int amtToSplit, int amtNeeded) {
        // STUB
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void addToChipStacks(Chip c) {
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
    // EFFECTS: converts a bankroll of chips to a bankroll of integers for user purposes
    public ArrayList<Integer> getBankroll(ArrayList<Chip> bankroll) {
        ArrayList<Integer> intBankroll = new ArrayList<Integer>();
        for (Chip c: bankroll) {
            intBankroll.add(c.getValue());
        }
        return intBankroll;
    }

    // getter
    public int getBankrollTotal() {
        return bankrollTotal;
    }

    // getter
    public HashMap<String, Integer> getChipStacks() {
        return null;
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
    public int getTotalEarnings() {
        return totalEarnings;
    }

    // getter
    public ArrayList<Card> getHand() {
        return null;
    }

    // getter
    public String getStance() {
        return stance;
    }

    // getter
    public String getName() {
        return name;
    }

    // getter
    public int getBetSize() {
        return betSize;
    }

}
