package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Source: CPSC 210 JsonSerializationDemo
//         Frameworks largely modified for this application
public class PlayerData implements Writable {
    private String name;
    private int hitCount;
    private int standCount;
    private int totalDeposited;
    private int totalWithdrawn;
    private int bankrollValue;
    private Bankroll bankroll;
    // private int totalEarnings;
    // private ArrayList<Integer> betSizes;

    // EFFECTS: creates empty player data
    public PlayerData() {
        name = "user";
        hitCount = 0;
        standCount = 0;
        totalDeposited = 0;
        totalWithdrawn = 0;
        bankrollValue = 0;
        bankroll = new Bankroll();
        // totalEarnings = 0;
    }

    // MODIFIES: this
    // EFFECTS: adds chip to bankroll
    public void addChipToBankroll(Chip c) {
        bankroll.addChip(c);
    }

    // MODIFIES: this
    // EFFECTS: removes chip to bankroll
    public void removeChipFromBankroll(Chip c) {
        bankroll.removeChip(c);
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
    public void addToBankrollValue(int amount) {
        bankrollValue += amount;
    }


    // MODIFIES: this
    // EFFECTS: adds amount to totalEarnings
    // private void addtoTotalEarnings(int amount) {

    // }

    // MODIFIES: this
    // EFFECTS: removes amount to bankroll
    public void removeFromBankrollValue(int amount) {
        bankrollValue -= amount;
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
    public int getBankrollValue() {
        return bankrollValue;
    }

    // getter
    public ArrayList<Chip> getBankrollChips() {
        return bankroll.getChips();
    }

    // getter
    public ArrayList<Integer> getBankrollChipValues() {
        return bankroll.getChipValues();
    }

    // getter
    public String getName() {
        return name;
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
    public void setBankrollValue(int amount) {
        bankrollValue = amount;
    }

    // setter
    public void setBankroll(ArrayList<Chip> chips) {
        bankroll.setChips(chips);
    }

    // setter
    public void setName(String name) {
        this.name = name;
    }

    // setter
    // public void setTotalEarnings(int amount) {
        // stub
    // }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("hitCount", hitCount);
        json.put("standCount", standCount);
        json.put("totalDeposited", totalDeposited);
        json.put("totalWithdrawn", totalWithdrawn);
        json.put("bankroll", bankrollValue);
        json.put("bankroll chips", addChipsToJson());
        // json.put("totalEarnings", totalEarnings);
        return json;
    }

    private JSONArray addChipsToJson() {
        JSONArray json = new JSONArray();
        for (Chip c: getBankrollChips()) {
            JSONObject jsonChip = new JSONObject();
            json.put(jsonChip.put("chip", c.getValue()));
        }
        return json;
    }
    
}
