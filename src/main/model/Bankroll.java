package model;

import java.util.ArrayList;

public class Bankroll {
    private ArrayList<Chip> bankrollBackEnd;
    private ArrayList<Integer> bankrollUser;

    public Bankroll() {
        bankrollBackEnd = new ArrayList<Chip>();
        bankrollUser = new ArrayList<Integer>();
    }
}
