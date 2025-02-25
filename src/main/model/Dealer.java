package model;

import java.util.ArrayList;

public class Dealer {
    private int totalHandValue;
    private ArrayList<Card> hand;
    private Shoe shoe;

    // EFFECTS: constructs a dealer with given shoe, and no current hand
    public Dealer(Shoe s) {
        shoe = s;
        hand = new ArrayList<Card>();
    }
}
