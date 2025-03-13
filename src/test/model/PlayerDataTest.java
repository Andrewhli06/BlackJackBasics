package model;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;

public class PlayerDataTest {
    private PlayerData testPlayerData;
    private ArrayList<Chip> testChips;
    private ArrayList<Integer> testChipValues;
    private Chip testChip1;
    private Chip testChip2;
    private Chip testChip3;
    private Chip testChip4;


    @BeforeEach
    void runBefore() {
        testPlayerData = new PlayerData();
        testChipValues = new ArrayList<>();
        testChips = new ArrayList<>();
        testChip1 = new Chip(25);
        testChip2 = new Chip(1);
        testChip3 = new Chip(1000);
        testChip4 = new Chip(5);
        assertEquals(0, testPlayerData.getHitCount());
        assertEquals(0, testPlayerData.getStandCount());
        assertEquals(0, testPlayerData.getTotalDeposited());
        assertEquals(0, testPlayerData.getTotalWithdrawn());
        assertEquals(0, testPlayerData.getBankrollValue());
        assertTrue(testPlayerData.getBankrollChips().isEmpty());
    }

    @Test
    void testAddChipToBankrollOnce() {
        testChips.add(testChip1);
        testChipValues.add(testChip1.getValue());
        testPlayerData.addChipToBankroll(testChip1);
        assertEquals(testChips, testPlayerData.getBankrollChips());
        assertEquals(testChipValues, testPlayerData.getBankrollChipValues());
    }

    @Test
    void testAddchipToBankrollMultipleTimes() {
        testChips.add(testChip1);
        testChips.add(testChip2);
        testChips.add(testChip3);
        testChips.add(testChip4);
        testChipValues.add(testChip1.getValue());
        testChipValues.add(testChip2.getValue());
        testChipValues.add(testChip3.getValue());
        testChipValues.add(testChip4.getValue());
        testPlayerData.addChipToBankroll(testChip1);
        testPlayerData.addChipToBankroll(testChip2);
        testPlayerData.addChipToBankroll(testChip3);
        testPlayerData.addChipToBankroll(testChip4);
        assertEquals(testChips, testPlayerData.getBankrollChips());
        assertEquals(testChipValues, testPlayerData.getBankrollChipValues());
    }

    @Test
    void testRemoveChipFromBankrollOnce() {
        testChips.add(testChip1);
        testPlayerData.addChipToBankroll(testChip1);
        assertEquals(testChips, testPlayerData.getBankrollChips());

        testPlayerData.removeChipFromBankroll(testChip1);
        assertTrue(testPlayerData.getBankrollChips().isEmpty());
        assertTrue(testPlayerData.getBankrollChipValues().isEmpty());
    }

    @Test
    void testRemoveChipFromBankrollMultipleTimes() {
        testChips.add(testChip2);
        testChips.add(testChip3);
        testChips.add(testChip4);
        testPlayerData.addChipToBankroll(testChip1);
        testPlayerData.addChipToBankroll(testChip2);
        testPlayerData.addChipToBankroll(testChip3);
        testPlayerData.addChipToBankroll(testChip4);
        testPlayerData.removeChipFromBankroll(testChip1);
        assertEquals(testChips, testPlayerData.getBankrollChips());
        testPlayerData.removeChipFromBankroll(testChip2);
        testChips.remove(testChip2);
        assertEquals(testChips, testPlayerData.getBankrollChips());
        testPlayerData.removeChipFromBankroll(testChip3);
        testChips.remove(testChip3);
        assertEquals(testChips, testPlayerData.getBankrollChips());
        
    }

    @Test
    void testAddToHitCountOnce() {
        testPlayerData.addToHitCount();
        assertEquals(1, testPlayerData.getHitCount());
    }

    @Test
    void testAddToHitCountMultipleTimes() {
        testPlayerData.addToHitCount();
        assertEquals(1, testPlayerData.getHitCount());
        testPlayerData.addToHitCount();
        assertEquals(2, testPlayerData.getHitCount());
        testPlayerData.addToHitCount();
        assertEquals(3, testPlayerData.getHitCount());
    }

    @Test
    void testAddToStandCountOnce() {
        testPlayerData.addToStandCount();
        assertEquals(1, testPlayerData.getStandCount());
    }
    
    @Test
    void testAddToStandCountMultipleTimes() {
        testPlayerData.addToStandCount();
        assertEquals(1, testPlayerData.getStandCount());
        testPlayerData.addToStandCount();
        assertEquals(2, testPlayerData.getStandCount());
        testPlayerData.addToStandCount();
        assertEquals(3, testPlayerData.getStandCount());        
    }

    @Test
    void testAddToTotalDepositedOnce() {
        testPlayerData.addToTotalDeposited(100);
        assertEquals(100, testPlayerData.getTotalDeposited());
    }

    @Test
    void testAddToTotalDepositedMultipleTimes() {
        testPlayerData.addToTotalDeposited(100);
        assertEquals(100, testPlayerData.getTotalDeposited());
        testPlayerData.addToTotalDeposited(230);
        assertEquals(330, testPlayerData.getTotalDeposited());
        testPlayerData.addToTotalDeposited(320);
        assertEquals(650, testPlayerData.getTotalDeposited());
    }

    @Test
    void testAddToTotalWithdrawnOnce() {
        testPlayerData.addToTotalWithdrawn(50);
        assertEquals(50, testPlayerData.getTotalWithdrawn());
    }

    @Test
    void testAddToTotalWithdrawnMultipleTimes() {
        testPlayerData.addToTotalWithdrawn(50);
        assertEquals(50, testPlayerData.getTotalWithdrawn());
        testPlayerData.addToTotalWithdrawn(70);
        assertEquals(120, testPlayerData.getTotalWithdrawn());
        testPlayerData.addToTotalWithdrawn(90);
        assertEquals(210, testPlayerData.getTotalWithdrawn());
    }

    @Test
    void testAddToBankrollOnce() {
        testPlayerData.addToBankrollValue(200);
        assertEquals(200, testPlayerData.getBankrollValue());
    }

    @Test
    void testAddToBankrollMultipleTimes() {
        testPlayerData.addToBankrollValue(200);
        assertEquals(200, testPlayerData.getBankrollValue());
        testPlayerData.addToBankrollValue(120);
        assertEquals(320, testPlayerData.getBankrollValue());
        testPlayerData.addToBankrollValue(10);
        assertEquals(330, testPlayerData.getBankrollValue());
    }

    @Test
    void testRemoveFromBankrollOnce() {
        testPlayerData.addToBankrollValue(200);
        assertEquals(200, testPlayerData.getBankrollValue());
        testPlayerData.removeFromBankrollValue(100);
        assertEquals(100, testPlayerData.getBankrollValue());
    }

    @Test
    void testRemoveFromBankrollMultipleTimes() {
        testPlayerData.addToBankrollValue(200);
        assertEquals(200, testPlayerData.getBankrollValue());
        testPlayerData.removeFromBankrollValue(100);
        assertEquals(100, testPlayerData.getBankrollValue());
        testPlayerData.removeFromBankrollValue(50);
        assertEquals(50, testPlayerData.getBankrollValue());
        testPlayerData.removeFromBankrollValue(15);
        assertEquals(35, testPlayerData.getBankrollValue());
    }
}
