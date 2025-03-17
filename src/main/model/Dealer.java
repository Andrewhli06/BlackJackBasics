package model;

import java.util.ArrayList;

public class Dealer {
    private int totalHandValue;
    private ArrayList<Card> cards;
    private Player player;
    private ArrayList<String> faceValues;
    private GameData data;

    // EFFECTS: constructs a dealer with given shoe, and no current hand
    public Dealer(ArrayList<Card> combinedShoe, Player p, GameData gameData) {
        data = gameData;
        data.setCombinedShoe(combinedShoe);
        cards = data.getCombinedShoe();
        faceValues = new ArrayList<String>();
        totalHandValue = 0;
        player = p;
    }

    // EFFECTS: deals next card in shoe to player
    public void dealToPlayer() {
        player.addCardToHand(cards.get(cards.size() - 1));
        cards.remove(cards.size() - 1);
    }

    // EFFECTS: deals next card in shoe to self
    public void dealToSelf() {
        data.addCardToDealerHand(cards.get(cards.size() - 1));
        cards.remove(cards.size() - 1);
    }

    // MODIFIES: this
    // EFFECTS: resets hand for next round
    public void resetHand() {
        data.resetDealerHand();
    }

    // getter
    // MODIFIES: this
    // EFFECTS: sums up total hand value
    public int getTotalHandBlackJackValue() {
        ArrayList<Card> hand = data.getDealerHand();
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
        return data.getDealerHand();
    }

    // getter
    // EFFECTS: converts hand to face values of cards for user purposes
    public ArrayList<String> getHandFaceValues() {
        ArrayList<Card> hand = data.getDealerHand();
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
    public ArrayList<Card> getCards() {
        return cards;
    }
}
