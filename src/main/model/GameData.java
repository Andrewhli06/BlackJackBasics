package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class GameData implements Writable {
    private ArrayList<Card> playerHand;
    private ArrayList<Card> dealerHand;
    private Shoe shoe;
    private ArrayList<Card> combinedShoe;
    private static final int DEFAULT_SHOE_DECKS = 1;

    // EFFECTS: creates empty game data
    public GameData() {
        playerHand = new ArrayList<Card>();
        dealerHand = new ArrayList<Card>();
        shoe = new Shoe(DEFAULT_SHOE_DECKS);
        combineShoe(shoe);
    }

    // MODIFIES: this
    // EFFECTS: adds c to player hand
    public void addCardToPlayerHand(Card c) {
        playerHand.add(c);
    }

    // MODIFIES: this
    // EFFECTS: adds c to dealer hand
    public void addCardToDealerHand(Card c) {
        dealerHand.add(c);
    }

    // MODIFIES: this
    // EFFECTS: resets player hand
    public void resetPlayerHand() {
        playerHand = new ArrayList<Card>();
    }

    // MODIFIES: this
    // EFFECTS: resets dealer hand
    public void resetDealerHand() {
        dealerHand = new ArrayList<Card>();
    }

    // MODIFIES: this
    // EFFECTS: combines all the decks in the shoe
    public void combineShoe(Shoe s) {
        combinedShoe = new ArrayList<Card>();
        for (Deck d : s.getDecks()) {
            combinedShoe.addAll(d.getCards());
        }
    }

    // getter
    public ArrayList<Card> getCombinedShoe() {
        return combinedShoe;
    }

    // getter
    public ArrayList<Card> getPlayerHand() {
        return playerHand;
    }

    // getter
    public ArrayList<Card> getDealerHand() {
        return dealerHand;
    }

    // setter
    public void setPlayerHand(ArrayList<Card> hand) {
        playerHand = hand;
    }

    // setter
    public void setDealerHand(ArrayList<Card> hand) {
        dealerHand = hand;
    }

    // setter
    public void setShoe(Shoe shoe) {
        this.shoe = shoe;
        combineShoe(this.shoe);
    }

    // setter
    public void setCombinedShoe(ArrayList<Card> cards) {
        combinedShoe = cards;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("dealer's hand", addCardsToJson(dealerHand));
        json.put("player's hand", addCardsToJson(playerHand));
        json.put("cards in shoe", addCardsToJson(combinedShoe));
        return json;
    }

    private JSONArray addCardsToJson(ArrayList<Card> cards) {
        JSONArray jsonArray = new JSONArray();
        for (Card c : cards) {
            JSONObject jsonCard = new JSONObject();
            jsonCard.put("suit", c.getSuit());
            jsonCard.put("face value", c.getFaceValue());
            jsonArray.put(jsonCard);
        }
        return jsonArray;
    }

}
