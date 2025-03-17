package model;

import java.util.ArrayList;

public class Shoe {
    private ArrayList<Deck> decks;
    private ArrayList<Card> combinedShoe;

    // REQUIRES: decks > 0
    public Shoe(int decks) {
        this.decks = new ArrayList<Deck>();
        for (int i = 0; i < decks; i++) {
            this.decks.add(new Deck());
        }
        combineShoe(this.decks);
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

    // MODIFIES: this
    // EFFECTS: combines all the decks in the shoe
    public void combineShoe(ArrayList<Deck> decks) {
        combinedShoe = new ArrayList<Card>();
        for (Deck d : decks) {
            combinedShoe.addAll(d.getCards());
        }
    }

    // getter
    public ArrayList<Deck> getDecks() {
        return decks;
    }

    // getter
    public ArrayList<Card> getCards() {
        return combinedShoe;
    }

}
