package model;

public class Card {
    private String suit;
    private String colour;
    public int faceValue;
    public int blackJackValue;

    public Card(String suit, String colour, int faceValue, int blackJackValue) {
        this.suit = suit;
        this.colour = colour;
        this.faceValue = faceValue;
        this.blackJackValue = blackJackValue;

    }
}
