package model;

import java.util.ArrayList;

public class Bankroll {
    private ArrayList<Chip> bankrollBackEnd;
    private ArrayList<Integer> bankrollUser;

    // EFFECTS: constructs an empty bankroll
    public Bankroll() {
        bankrollBackEnd = new ArrayList<Chip>();
    }

    // MODIFIES: this
    // EFFECTS: adds chip to the bankroll
    public void addChip(Chip c) {
        bankrollBackEnd.add(c);
    }

    // MODIFIES: this
    // EFFECTS: removes chip from bankroll
    public void removeChip(Chip c) {
        bankrollBackEnd.remove(c);

    }

    // getter
    public ArrayList<Chip> getChips() {
        return bankrollBackEnd;
    }

    // getter
    // EFFECTS: converts a bankroll of chips to a bankroll of integers for user purposes
    public ArrayList<Integer> getChipValues() {
        bankrollUser = new ArrayList<Integer>();
        for (Chip c: bankrollBackEnd) {
            bankrollUser.add(c.getValue());
        }
        return bankrollUser;
    }

}
