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


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + value;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Chip other = (Chip) obj;
        if (value != other.value) {
            return false;
        }
        return true;
    }

}
