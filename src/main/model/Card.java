package model;

import java.util.ArrayList;
import java.util.Collections;

public class Card {
    private String suit;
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
        } else if (faceValue.equals("A")) { // TODO: still need to implement choice for 1 or 11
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

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((suit == null) ? 0 : suit.hashCode());
        result = prime * result + ((faceValue == null) ? 0 : faceValue.hashCode());
        return result;
    }

    @Override
    @SuppressWarnings("methodlength")
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }    
        if (getClass() != obj.getClass()) {
            return false;
        }
        Card other = (Card) obj;
        if (suit == null) {
            if (other.suit != null) {
                return false;
            }
        } else if (!suit.equals(other.suit)) {
            return false;
        }
        if (faceValue == null) {
            if (other.faceValue != null) {
                return false;
            }
        } else if (!faceValue.equals(other.faceValue)) {
            return false;
        }
        return true;
    }
}
