package model;

public class Card {
    private String suit;
    private String colour;
    public int faceValue;
    public int blackJackValue;

    public Card(String suit, int faceValue) {
        this.suit = suit;
        this.faceValue = faceValue;

    }
}
