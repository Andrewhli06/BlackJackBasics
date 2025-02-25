package model;

import java.util.ArrayList;

public class Shoe {
    private ArrayList<Deck> shoeDecks;
    private ArrayList<Card> shoe;
    // REQUIRES: decks > 0
    public Shoe(int decks) {
        shoeDecks = new ArrayList<Deck>();
        for (int i = 0; i < decks; i++) {
            shoeDecks.add(new Deck());
        }
    }

    // MODIFIES: this
    // EFFECTS: adds another deck to the shoe
    public void addDeck() {
        shoeDecks.add(new Deck());
    }

    // MODIFIES: this
    // EFFECTS: removes amount of decks from shoe
    public void removeDeck() {
        shoeDecks.remove(shoeDecks.size() - 1);
    }


    // getter
    public ArrayList<Deck> getShoeDecks() {
        return shoeDecks;
    }
}
