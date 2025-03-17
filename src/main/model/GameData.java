package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

public class GameData implements Writable {
    private ArrayList<Card> playerHand;
    private ArrayList<Card> dealerHand;

    // EFFECTS: creates empty game data
    public GameData() {
        // stub: something to do with shoe cards, dealer hand, player hand, as well as
        // dealer object information
        playerHand = new ArrayList<Card>();
        dealerHand = new ArrayList<Card>();
    }

    // MODIFIES: this
    // EFFECTS: adds c to player hand
    public void addCardToPlayerHand(Card c) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: adds c to dealer hand
    public void addCardToDealerHand(Card c) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: resets player hand
    public void resetPlayerHand() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: resets dealer hand
    public void resetDealerHand() {
        // stub
    }

    // getter
    public ArrayList<Card> getPlayerHand(ArrayList<Card> hand) {
        return null;
    }

    // getter
    public ArrayList<Card> getDealerHand(ArrayList<Card> hand) {
        return null;
    }

    // setter
    public void setPlayerHand(ArrayList<Card> hand) {
        // stub
    }

    // setter
    public void setDealerHand(ArrayList<Card> hand) {
        // stub
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // add stuff to json object
        return json;
    }

}
