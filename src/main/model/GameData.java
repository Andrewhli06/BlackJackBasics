package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Source: CPSC 210 JsonSerializationDemo
//         Frameworks largely modified for this application
public class GameData implements Writable {
    private ArrayList<Card> playerHand;
    private ArrayList<Card> dealerHand;
    private ArrayList<Card> combinedShoe;

    // EFFECTS: creates empty game data
    public GameData() {
        playerHand = new ArrayList<Card>();
        dealerHand = new ArrayList<Card>();
        combinedShoe = new ArrayList<Card>();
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
