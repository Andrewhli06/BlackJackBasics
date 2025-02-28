package model;

import java.util.ArrayList;

public class Statistics {
    private int hitCount;
    private int standCount;
    private int totalDeposited;
    private int totalWithdrawn;
    private int totalEarnings;
    private int totalHandValue;
    private ArrayList<Integer> betSizes;

    public Statistics() {
        hitCount = 0;
        standCount = 0;
        totalDeposited = 0;
        totalWithdrawn = 0;
        totalEarnings = 0;
        totalHandValue = 0;
    }
}
