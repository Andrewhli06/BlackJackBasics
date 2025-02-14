package model;

import java.util.ArrayList;
import java.util.Collections;

public class Card {
    private String suit;
    private String colour;
    private int faceValue;
    private ArrayList<String> faceCards;
    private int blackJackValue;

    public Card(String suit, String faceValue) {
        faceCards = new ArrayList<String>();
        Collections.addAll(faceCards, "A", "J", "Q", "K");
        this.suit = suit;
        
    }
}
