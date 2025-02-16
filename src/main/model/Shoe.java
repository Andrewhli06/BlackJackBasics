package model;

import java.util.ArrayList;

public class Shoe {
    private ArrayList<Deck> shoe;
    public Shoe(int decks) {
        for (int i = 0; i < decks; i++) {
            shoe.add(new Deck());
        }
    }


    // getter
    public ArrayList<Deck> getDecks() {
        return null;
    }
}
