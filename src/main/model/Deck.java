package model;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private ArrayList<String> faceValues;
    private ArrayList<Card> cards;
    private ArrayList<String> suits;

    // EFFECTS: creates a deck with 52 cards
    public Deck() {
        faceValues = new ArrayList<String>();
        cards = new ArrayList<Card>();
        suits = new ArrayList<String>();
        Collections.addAll(faceValues,"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K");
        Collections.addAll(suits, "spades", "clubs", "hearts", "diamonds");

        for (int i = 0; i < suits.size(); i++) {
            for (int j = 0; j < faceValues.size(); j++) {
                cards.add(new Card(suits.get(i), faceValues.get(j)));
            }
        }
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    // public Deck shuffle(Deck d) {
    //     return null;
    // }

    // getter
    public ArrayList<Card> getCards() {
        return cards;
    }

}
