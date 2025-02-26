package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Player {
    private String name;
    private Bankroll bankroll;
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
    private ArrayList<String> faceValues;
    private int totalHandValue;

    // EFFECTS: constructs a player with given name, bankroll, and chipStacks with
    // chips appropriate to amount
    // no hitCount, standCount, or associated statistics
    // empty hand
    // idle stance
    public Player(String name, int amount) {
        this.name = name;
        bankroll = new Bankroll();
        chipStacks = new HashMap<String, Integer>();
        hand = new ArrayList<Card>();
        faceValues = new ArrayList<String>();
        hitCount = 0;
        standCount = 0;
        totalDeposited = 0;
        bankrollTotal = 0;
        deposit(amount);
        totalWithdrawn = 0;
        totalEarnings = 0;
        stance = "idle";
        totalHandValue = 0;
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
                bankroll.addChip(new Chip(possibleValues.get(i)));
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
       // int originalAmount = amount;
        int bankrollSize = bankroll.getChips().size();
        Collections.reverse(bankroll.getChips());
        for (int i = bankrollSize - 1; i >= 0; i--) {
            if (amount - bankroll.getChips().get(i).getValue() >= 0) {
                amount -= bankroll.getChips().get(i).getValue();
                   // removeFromChipStacks(...)
                bankroll.removeChip(bankroll.getChips().get(i));
            }
        }
        Collections.reverse(bankroll.getChips());
        // if exact amount does not appear in bankroll...
        // if (amount != 0) {
        //     System.out.println("Sorry! We are unable to split chips at the moment!");
        // }

    }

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
    // public void resetStatistics() {
    //     // STUB
    // }

    // getter
    // EFFECTS: converts hand to face values of cards for user purposes
    public ArrayList<String> getHandFaceValues() {
        if (!hand.isEmpty()) {
            for (Card c: hand) {
                faceValues.add(c.getFaceValue());
            }
            return faceValues;
        }
        faceValues = new ArrayList<String>();
        return faceValues;
    }

    // getter
    // MODIFIES: this
    // EFFECTS: sums up total hand value
    public int getTotalHandValue() {
        if (!hand.isEmpty()) {
            for (Card c : hand) {
                totalHandValue += c.getBlackJackValue();
            }
            return totalHandValue;
        }
        totalHandValue = 0;
        return totalHandValue;
    }

    // MODIFIES: this
    // EFFECTS: adds a card to player's hand
    public void addCardToHand(Card c) {
        hand.add(c);
    }

    // MODIFIES: this
    // EFFECTS: resets player hand for next round
    public void resetHand() {
        hand = new ArrayList<Card>();
    }

    // REQUIRES: amount <= bankrollTotal
    // setter
    public void setBetSize(int amount) {
        betSize = amount;
    }

    // getter
    public ArrayList<Integer> getBankroll() {
        return bankroll.getChipValues();
    }

    // getter
    public int getBankrollTotal() {
        return bankrollTotal;
    }

    // getter
    // public HashMap<String, Integer> getChipStacks() {
    //     return null;
    // }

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
        return hand;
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
