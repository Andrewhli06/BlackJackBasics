package model;

import java.util.ArrayList;

public class Dealer {
    private int totalHandValue;
    private ArrayList<Card> combinedShoe;
    private Player player;
    private ArrayList<String> faceValues;
    private GameData gameData;

    // EFFECTS: constructs a dealer with given shoe, and no current hand
    public Dealer(Shoe s, Player p, GameData gameData) {
        this.gameData = gameData;
        combinedShoe = new ArrayList<Card>();
        faceValues = new ArrayList<String>();
        combineShoe(s);
        totalHandValue = 0;
        player = p;
    }

    // EFFECTS: deals next card in shoe to player
    public void dealToPlayer() {
        player.addCardToHand(combinedShoe.get(combinedShoe.size() - 1));
        combinedShoe.remove(combinedShoe.size() - 1);
    }

    // EFFECTS: deals next card in shoe to self
    public void dealToSelf() {
        gameData.addCardToDealerHand(combinedShoe.get(combinedShoe.size() - 1));
        combinedShoe.remove(combinedShoe.size() - 1);
    }

    // MODIFIES: this
    // EFFECTS: combines all the decks in the shoe
    public void combineShoe(Shoe s) {
        for (Deck d : s.getDecks()) {
            combinedShoe.addAll(d.getCards());
        }
    }

    // MODIFIES: this
    // EFFECTS: resets hand for next round
    public void resetHand() {
        gameData.resetDealerHand();
    }

    // getter
    // MODIFIES: this
    // EFFECTS: sums up total hand value
    public int getTotalHandBlackJackValue() {
        ArrayList<Card> hand = gameData.getDealerHand();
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

    // getter
    public ArrayList<Card> getHand() {
        return gameData.getDealerHand();
    }

    // getter
    // EFFECTS: converts hand to face values of cards for user purposes
    public ArrayList<String> getHandFaceValues() {
        ArrayList<Card> hand = gameData.getDealerHand();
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
    public ArrayList<Card> getCombinedShoe() {
        return combinedShoe;
    }
}
