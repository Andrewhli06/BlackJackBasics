package model;

import java.util.ArrayList;

public class Dealer {
    private int totalHandValue;
    private ArrayList<Card> hand;
    private ArrayList<Card> combinedShoe;

    // EFFECTS: constructs a dealer with given shoe, and no current hand
    public Dealer(Shoe s) {
        hand = new ArrayList<Card>();
        combineShoe(s);
    }

    // EFFECTS: deals next card in shoe to player
    public void dealToPlayer() {

    }

    // EFFECTS: deals next card in shoe to self
    public void dealToSelf() {

    }

    // MODIFIES: this
    // EFFECTS: combines all the decks in the shoe
    public void combineShoe(Shoe s) {

    }

    // MODIFIES: this
    // EFFECTS: resets hand for next round
    public void resetHand() {

    }

    // getter
    // MODIFIES: this
    // EFFECTS: sums up total hand value
    public int getTotalHandValue() {
        return 0;
    }

    // getter
    public ArrayList<Card> getHand() {
        return null;
    }

    // getter
    // EFFECTS: converts hand to face values of cards for user purposes
    public ArrayList<String> getHandValues() {
        return null;
    }

    // getter
    public ArrayList<Card> getCombinedShoe() {
        return null;
    }
}
