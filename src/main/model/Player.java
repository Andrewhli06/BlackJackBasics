package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Player {
    private String name;
    private int betSize;
    private ArrayList<String> faceValues;
    private int totalHandValue;
    private PlayerData playerData;
    private GameData gameData;

    // EFFECTS: constructs a player with given name, bankroll with chips appropriate to amount
    // no hitCount, standCount, or associated statistics
    // empty hand
    // idle stance
    public Player(String name, int amount, PlayerData data, GameData gameData) {
        this.name = name;
        playerData = data;
        this.gameData = gameData;
        faceValues = new ArrayList<String>();
        totalHandValue = 0;
        betSize = 0;
        deposit(amount);
    }

    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: adds amount (in chips) to bankroll
    public void deposit(int amount) {
        ArrayList<Integer> possibleValues = new ArrayList<Integer>();
        ArrayList<Integer> amountInChips = new ArrayList<Integer>();
        int originalAmount = amount;
        Collections.addAll(possibleValues, 1000, 500, 100, 25, 5, 1);
        playerData.addToTotalDeposited(amount);
        playerData.addToBankrollValue(amount);
        for (int i = 0; i < possibleValues.size(); i++) {
            while (amount - possibleValues.get(i) >= 0) {
                amountInChips.add(possibleValues.get(i));
                playerData.addChipToBankroll(new Chip(possibleValues.get(i)));
                amount -= possibleValues.get(i);
            }
        }
        EventLog.getInstance().logEvent(new Event("Deposited " + originalAmount + " in chips: " + amountInChips));
    }

    // TODO: change the long .method.method.method thing
    // REQUIRES: amount >= 0
    // MODIFIES: this
    // EFFECTS: removes amount (in chips) from bankroll only if exact amount in
    // chips appears in bankroll
    // else prompts the user to split
    public void manualWithdraw(int amount) {
        playerData.addToTotalWithdrawn(amount);
        playerData.removeFromBankrollValue(amount);
        int originalAmount = amount;
        int bankrollSize = playerData.getBankrollChips().size();
        ArrayList<Integer> amountInChips = new ArrayList<Integer>();
        Collections.reverse(playerData.getBankrollChips());
        for (int i = bankrollSize - 1; i >= 0; i--) {
            if (amount - playerData.getBankrollChips().get(i).getValue() >= 0) {
                amountInChips.add(playerData.getBankrollChips().get(i).getValue());
                amount -= playerData.getBankrollChips().get(i).getValue();
                playerData.removeChipFromBankroll(playerData.getBankrollChips().get(i));
            }
        }
        Collections.reverse(playerData.getBankrollChips());
        EventLog.getInstance().logEvent(new Event("Withdrew " + originalAmount + " in chips: " + amountInChips));
        // if exact amount does not appear in bankroll...
        // if (amount != 0) {
        //     System.out.println("Sorry! We are unable to split chips at the moment!");
        // }

    }

    // MODIFIES: this
    // EFFECTS: sorts user chips into descending order
    public void sort() {
        ArrayList<Chip> playerChips = playerData.getBankrollChips();
        playerChips.sort(Comparator.comparingInt(chip -> chip.getValue()));
        Collections.reverse(playerChips);
        EventLog.getInstance().logEvent(new Event("Sorted chips in descending order"));
    }


    // EFFECTS: adds to player hit statistic
    public void hit() {
        playerData.addToHitCount();
        // EventLog.getInstance().logEvent(new Event("Hit"));
    }

    // EFFECTS: adds to player stand statistic
    public void stand() {
        playerData.addToStandCount();
        // EventLog.getInstance().logEvent(new Event("Stood"));
    }

    // MODIFIES: this
    // EFFECTS:
    // public void resetStatistics() {
    //     // STUB
    // }

    // getter
    // EFFECTS: converts hand to face values of cards for user purposes
    public ArrayList<String> getHandFaceValues() {
        ArrayList<Card> hand = gameData.getPlayerHand();
        if (!hand.isEmpty()) {
            faceValues = new ArrayList<String>();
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
        ArrayList<Card> hand = gameData.getPlayerHand();
        if (!hand.isEmpty()) {
            totalHandValue = 0;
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
        gameData.addCardToPlayerHand(c);
    }

    // MODIFIES: this
    // EFFECTS: resets player hand for next round
    public void resetHand() {
        gameData.resetPlayerHand();
    }

    // REQUIRES: amount <= bankrollTotal
    // setter
    public void setBetSize(int amount) {
        betSize = amount;
    }

    // getter
    public ArrayList<Integer> getBankroll() {
        return playerData.getBankrollChipValues();
    }

    // getter
    public int getBankrollTotal() {
        return playerData.getBankrollValue();
    }

    // getter
    public ArrayList<Card> getHand() {
        return gameData.getPlayerHand();
    }

    // getter
    public String getName() {
        return name;
    }

    // getter
    public int getBetSize() {
        return betSize;
    }

    // getter
    public PlayerData getData() {
        return playerData;
    }

}
