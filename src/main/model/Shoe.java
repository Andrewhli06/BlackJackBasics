package model;

import java.util.ArrayList;

public class Shoe {
    private ArrayList<Deck> shoe;
    // REQUIRES: decks > 0
    public Shoe(int decks) {
        shoe = new ArrayList<Deck>();
        for (int i = 0; i < decks; i++) {
            shoe.add(new Deck());
        }
    }

    // MODIFIES: this
    // EFFECTS: adds another deck to the shoe
    public void addDeck() {
        shoe.add(new Deck());
    }

    // MODIFIES: this
    // EFFECTS: removes amount of decks from shoe
    public void removeDeck() {
        shoe.remove(shoe.size() - 1);
    }


    // getter
    public ArrayList<Deck> getShoe() {
        return shoe;
    }
}
