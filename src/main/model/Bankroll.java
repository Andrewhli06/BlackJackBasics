package model;

import java.util.ArrayList;

public class Bankroll {
    private ArrayList<Chip> bankrollBackEnd;
    private ArrayList<Integer> bankrollUser;

    // EFFECTS: constructs an empty bankroll
    public Bankroll() {
        bankrollBackEnd = new ArrayList<Chip>();
        bankrollUser = new ArrayList<Integer>();
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void addChip(Chip c) {

    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS:
    public void removeChip(Chip c) {

    }

    // getter
    public ArrayList<Chip> getChips() {
        return null;
    }

    // getter
    // EFFECTS: converts a bankroll of chips to a bankroll of integers for user purposes
    public ArrayList<Integer> getChipValues() {
        return null;
    }

}
