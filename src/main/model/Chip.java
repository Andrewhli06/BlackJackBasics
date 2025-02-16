package model;

import java.util.ArrayList;
import java.util.Collections;

public class Chip {
    private int value;
    private ArrayList<Integer> possibleValues;

    public Chip(int value) {
        this.value = value;
        possibleValues = new ArrayList<Integer>();
        Collections.addAll(possibleValues, 1000, 500, 100, 25, 5, 1);
    }

    // getter
    public ArrayList<Integer> getPossibleValues() {
        return null;
    }
}
