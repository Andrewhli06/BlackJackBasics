package model;

import java.util.ArrayList;
import java.util.Collections;

public class Card {
    private String suit;
    private String colour;
    private String faceValue;
    private ArrayList<String> faceCards;
    private int blackJackValue;

    public Card(String suit, String faceValue) {
        faceCards = new ArrayList<String>();
        Collections.addAll(faceCards, "J", "Q", "K");
        this.suit = suit;
        this.faceValue = faceValue; 
        blackJackValue = getBlackJackValue();    
    }

    // getter
    // EFFECTS: converts face value to black jack value
    public int getBlackJackValue() {
        if (faceCards.contains(faceValue)) {
            return 10;
        } 
        else if (faceValue.equals("A")) { // still need to implement choice for 1 or 11
            return 11;
        } else {
            return Integer.parseInt(faceValue);
        }
    }

    // getter
    public String getFaceValue() {
        return faceValue;
    }

    // getter
    public String getSuit() {
        return suit;
    }
}
