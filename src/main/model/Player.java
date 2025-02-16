package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Player {
    private String name;
    private ArrayList<Chip> bankrollBackEnd;
    private ArrayList<Integer> bankrollUser;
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
        bankrollBackEnd = new ArrayList<Chip>();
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
            while (amount - possibleValues.get(i) >= 0) {
                bankrollBackEnd.add(new Chip(possibleValues.get(i)));
                // addToChipStacks(new Chip(possibleValues.get(i)));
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
        totalWithdrawn += amount;
        bankrollTotal -= amount;
        // bankrollBackEnd.sort((a, b) -> {
        //     if (a.getValue() < b.getValue()) return -1;
        //     if (a.getValue() > b.getValue()) return 1;
        //     return 0; });
        int originalAmount = amount;
        ArrayList<Chip> originalBankrollBackend = bankrollBackEnd;
        int bankrollSize = bankrollBackEnd.size();
        Collections.reverse(bankrollBackEnd);
        for (int i = bankrollSize - 1; i >= 0; i--) {
            if (amount - bankrollBackEnd.get(i).getValue() >= 0) {
                amount -= bankrollBackEnd.get(i).getValue();
                   // removeFromChipStacks(...)
                bankrollBackEnd.remove(bankrollBackEnd.get(i));
            }
        }
        Collections.reverse(bankrollBackEnd);
        // if exact amount does not appear in bankroll...
        if (amount != 0) {
            System.out.println("Sorry! We are unable to aplit chips at the moment!");
        }

    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    //public void splitChip(int amtToSplit, int amtNeeded) {
        // STUB
    //}

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    // public void addToChipStacks(Chip c) {
    //     // STUB
    // }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    // public void removeFromChipStacks(Chip c) {
    //     // STUB
    // }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    // public void hit() {
    //     // STUB
    // }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    // public void stand() {
    //     // STUB
    // }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    // public void reset() {
    //     // STUB
    // }

    // REQUIRES: amount >= bankrollTotal
    // setter
    public void setBetSize(int amount) {
        betSize = amount;
    }

    // getter
    // EFFECTS: converts a bankroll of chips to a bankroll of integers for user purposes
    public ArrayList<Integer> getBankroll() {
        bankrollUser = new ArrayList<Integer>();
        for (Chip c: bankrollBackEnd) {
            bankrollUser.add(c.getValue());
        }
        return bankrollUser;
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
