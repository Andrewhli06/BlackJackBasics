package model;

import java.util.ArrayList;

public class Bankroll {
    private ArrayList<Chip> chips;
    private ArrayList<Integer> chipValues;

    // EFFECTS: constructs an empty bankroll
    public Bankroll() {
        chips = new ArrayList<Chip>();
    }

    // MODIFIES: this
    // EFFECTS: adds chip to the bankroll
    public void addChip(Chip c) {
        chips.add(c);
    }

    // MODIFIES: this
    // EFFECTS: removes chip from bankroll
    public void removeChip(Chip c) {
        chips.remove(c);

    }

    // getter
    public ArrayList<Chip> getChips() {
        return chips;
    }

    // getter
    // EFFECTS: converts a bankroll of chips to a bankroll of integers for user purposes
    public ArrayList<Integer> getChipValues() {
        chipValues = new ArrayList<Integer>();
        for (Chip c: chips) {
            chipValues.add(c.getValue());
        }
        return chipValues;
    }

    // setter
    public void setChips(ArrayList<Chip> chips) {
        this.chips = chips;
    }

}
