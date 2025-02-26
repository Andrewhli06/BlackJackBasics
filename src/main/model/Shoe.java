package model;

import java.util.ArrayList;

public class Shoe {
    private ArrayList<Deck> decks;
    
    // REQUIRES: decks > 0
    public Shoe(int decks) {
        this.decks = new ArrayList<Deck>();
        for (int i = 0; i < decks; i++) {
            this.decks.add(new Deck());
        }
    }

    // MODIFIES: this
    // EFFECTS: adds another deck to the shoe
    public void addDeck() {
        decks.add(new Deck());
    }

    // MODIFIES: this
    // EFFECTS: removes amount of decks from shoe
    public void removeDeck() {
        decks.remove(decks.size() - 1);
    }


    // getter
    public ArrayList<Deck> getDecks() {
        return decks;
    }
}
