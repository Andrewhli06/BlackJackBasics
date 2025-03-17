package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

public class GameData implements Writable {
    private ArrayList<Card> playerHand;
    private ArrayList<Card> dealerHand;

    public GameData() {
        // stub: something to do with shoe cards, dealer hand, player hand, as well as dealer object information
        playerHand = new ArrayList<Card>();
        dealerHand = new ArrayList<Card>();
    }

    public void addCardToPlayerHand(Card c) {
        // stub
    }

    public void addCardToDealerHand(Card c) {
        // stub
    }

    public void setPlayerHand(ArrayList<Card> hand) {
        // stub
    }

    public void setDealerHand(ArrayList<Card> hand) {
        // stub
    }

    public void resetPlayerHand() {
        // stub
    }

    public void resetDealerHand() {
        // stub
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // add stuff to json object
        return json;
    }

}
