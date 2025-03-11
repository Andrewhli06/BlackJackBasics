package model;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.*;
import org.junit.jupiter.api.BeforeEach;

public class PlayerDataTest {
    private PlayerData testPlayerData;

    @BeforeEach
    void runBefore() {
        testPlayerData = new PlayerData();
        assertEquals(0, testPlayerData.getHitCount());
        assertEquals(0, testPlayerData.getStandCount());
        assertEquals(0, testPlayerData.getTotalDeposited());
        assertEquals(0, testPlayerData.getTotalWithdrawn());
        assertEquals(0, testPlayerData.getBankrollValue());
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
