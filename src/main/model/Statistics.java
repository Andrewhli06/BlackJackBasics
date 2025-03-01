package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

// TODO: refactor this class to be called "PlayerData"
// TODO: allow user to save more data: bankroll (chips), name, etc.
public class Statistics implements Writable {
    private int hitCount;
    private int standCount;
    private int totalDeposited;
    private int totalWithdrawn;
    private int bankroll;
    // private int totalEarnings;
    // private ArrayList<Integer> betSizes;

    // EFFECTS: creates empty player statistics
    public Statistics() {
        hitCount = 0;
        standCount = 0;
        totalDeposited = 0;
        totalWithdrawn = 0;
        bankroll = 0;
        // totalEarnings = 0;
    }

    // MODIFIES: this
    // EFFECTS: adds 1 to hitCount
    public void addToHitCount() {
        hitCount++;
    }

    // MODIFIES: this
    // EFFECTS: adds 1 to standCount
    public void addToStandCount() {
        standCount++;
    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalDeposited
    public void addToTotalDeposited(int amount) {
        totalDeposited += amount;
    }

    // MODIFIES: this
    // EFFECTS: adds amount to totalWithdrawn
    public void addToTotalWithdrawn(int amount) {
        totalWithdrawn += amount;
    }

    // MODIFIES: this
    // EFFECTS: adds amount to bankroll
    public void addToBankroll(int amount) {
        bankroll += amount;
    }


    // MODIFIES: this
    // EFFECTS: adds amount to totalEarnings
    // private void addtoTotalEarnings(int amount) {

    // }

    // MODIFIES: this
    // EFFECTS: removes amount to bankroll
    public void removeFromBankroll(int amount) {
        bankroll -= amount;
    }

    // getter
    public int getHitCount() {
        return hitCount;
    }

    // getter
    public int getStandCount() {
        return standCount;
    }

    // getter
    public int getTotalDeposited() {
        return totalDeposited;
    }

    // getter
    public int getTotalWithdrawn() {
        return totalWithdrawn;
    }

    // getter
    public int getBankroll() {
        return bankroll;
    }

    // getter
    // public int getTotalEarnings() {
        // return 0;
    // }

    // setter
    public void setHitCount(int amount) {
        hitCount = amount;
    }

    // setter
    public void setStandCount(int amount) {
        standCount = amount;
    }

    // setter
    public void setTotalDeposited(int amount) {
        totalDeposited = amount;
    }

    // setter
    public void setTotalWithdrawn(int amount) {
        totalWithdrawn = amount; 
    }

    // setter
    public void setBankroll(int amount) {
        bankroll = amount;
    }

    // setter
    // public void setTotalEarnings(int amount) {
        // stub
    // }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("hitCount", hitCount);
        json.put("standCount", standCount);
        json.put("totalDeposited", totalDeposited);
        json.put("totalWithdrawn", totalWithdrawn);
        json.put("bankroll", bankroll);
        // json.put("totalEarnings", totalEarnings);
        return json;
    }
    
}
