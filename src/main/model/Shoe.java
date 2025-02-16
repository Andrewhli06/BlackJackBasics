package model;

import java.util.ArrayList;

public class Shoe {
    private ArrayList<Deck> shoe;
    public Shoe(int decks) {
        shoe = new ArrayList<Deck>();
        for (int i = 0; i < decks; i++) {
            shoe.add(new Deck());
        }
    }


    // getter
    public ArrayList<Deck> getShoe() {
        return shoe;
    }
}
