package model;

import java.util.ArrayList;
import java.util.Collections;

public class Chip {
    private int value;

    public Chip(int value) {
        this.value = value;    
    }

    // getter
    public int getValue() {
        return value;
    }

    // EFFECTS: splits a given chip into a variety of chips that satisfies reqAmt
    // public ArrayList<Chip> split(Chip c, int reqAmt) {
    //     return null;
    // }

}
