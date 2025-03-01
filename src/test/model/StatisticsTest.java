package model;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.*;
import org.junit.jupiter.api.BeforeEach;

public class StatisticsTest {
    private Statistics testStats;

    @BeforeEach
    void runBefore() {
        testStats = new Statistics();
        assertEquals(0, testStats.getHitCount());
        assertEquals(0, testStats.getStandCount());
        assertEquals(0, testStats.getTotalDeposited());
        assertEquals(0, testStats.getTotalWithdrawn());
        assertEquals(0, testStats.getBankroll());
    }

    @Test
    void testAddToHitCountOnce() {
        testStats.addToHitCount();
        assertEquals(1, testStats.getHitCount());
    }

    @Test
    void testAddToHitCountMultipleTimes() {
        testStats.addToHitCount();
        assertEquals(1, testStats.getHitCount());
        testStats.addToHitCount();
        assertEquals(2, testStats.getHitCount());
        testStats.addToHitCount();
        assertEquals(3, testStats.getHitCount());
    }

    @Test
    void testAddToStandCountOnce() {
        testStats.addToStandCount();
        assertEquals(1, testStats.getStandCount());
    }
    
    @Test
    void testAddToStandCountMultipleTimes() {
        testStats.addToStandCount();
        assertEquals(1, testStats.getStandCount());
        testStats.addToStandCount();
        assertEquals(2, testStats.getStandCount());
        testStats.addToStandCount();
        assertEquals(3, testStats.getStandCount());        
    }

    @Test
    void testAddToTotalDepositedOnce() {
        testStats.addToTotalDeposited(100);
        assertEquals(100, testStats.getTotalDeposited());
    }

    @Test
    void testAddToTotalDepositedMultipleTimes() {
        testStats.addToTotalDeposited(100);
        assertEquals(100, testStats.getTotalDeposited());
        testStats.addToTotalDeposited(230);
        assertEquals(330, testStats.getTotalDeposited());
        testStats.addToTotalDeposited(320);
        assertEquals(650, testStats.getTotalDeposited());
    }

    @Test
    void testAddToTotalWithdrawnOnce() {
        testStats.addToTotalWithdrawn(50);
        assertEquals(50, testStats.getTotalWithdrawn());
    }

    @Test
    void testAddToTotalWithdrawnMultipleTimes() {
        testStats.addToTotalWithdrawn(50);
        assertEquals(50, testStats.getTotalWithdrawn());
        testStats.addToTotalWithdrawn(70);
        assertEquals(120, testStats.getTotalWithdrawn());
        testStats.addToTotalWithdrawn(90);
        assertEquals(210, testStats.getTotalWithdrawn());
    }

    @Test
    void testAddToBankrollOnce() {
        testStats.addToBankroll(200);
        assertEquals(200, testStats.getBankroll());
    }

    @Test
    void testAddToBankrollMultipleTimes() {
        testStats.addToBankroll(200);
        assertEquals(200, testStats.getBankroll());
        testStats.addToBankroll(120);
        assertEquals(320, testStats.getBankroll());
        testStats.addToBankroll(10);
        assertEquals(330, testStats.getBankroll());
    }

    @Test
    void testRemoveFromBankrollOnce() {
        testStats.addToBankroll(200);
        assertEquals(200, testStats.getBankroll());
        testStats.removeFromBankroll(100);
        assertEquals(100, testStats.getBankroll());
    }

    @Test
    void testRemoveFromBankrollMultipleTimes() {
        testStats.addToBankroll(200);
        assertEquals(200, testStats.getBankroll());
        testStats.removeFromBankroll(100);
        assertEquals(100, testStats.getBankroll());
        testStats.removeFromBankroll(50);
        assertEquals(50, testStats.getBankroll());
        testStats.removeFromBankroll(15);
        assertEquals(35, testStats.getBankroll());
    }
}
