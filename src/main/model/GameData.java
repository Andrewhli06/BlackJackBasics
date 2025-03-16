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

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // add stuff to json object
        return json;
    }

}
