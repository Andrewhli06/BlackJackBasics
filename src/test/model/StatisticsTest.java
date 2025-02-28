package model;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.*;
import org.junit.jupiter.api.BeforeEach;

public class StatisticsTest {
    private Statistics testStats;
    private StringBuilder testStatsPrint;

    @BeforeEach
    void runBefore() {
        testStats = new Statistics();
        testStatsPrint = new StringBuilder();
        testStatsPrint.append("Here are your statistics:\n");
        testStatsPrint.append("Times you've hit: " + testStats.getHitCount() + "\t");
        testStatsPrint.append("Times you've stood: " + testStats.getStandCount() + "\t");
        testStatsPrint.append("Amount you've deposited: " + testStats.getTotalDeposited() + "\t");
        testStatsPrint.append("Amount you've withdrawn: " + testStats.getTotalWithdrawn() + "\t");
        testStatsPrint.append("Amount you've earned: coming soon!");
        assertEquals(0, testStats.getHitCount());
        assertEquals(0, testStats.getStandCount());
        assertEquals(0, testStats.getTotalDeposited());
        assertEquals(0, testStats.getTotalWithdrawn());
        assertEquals(testStatsPrint.toString(), testStats.getStatistics());
    }

    @Test
    void testAddToHitCountOnce() {
        testStats.addtoHitCount();
        assertEquals(1, testStats.getHitCount());
    }

    @Test
    void testAddToHitCountMultipleTimes() {
        testStats.addtoHitCount();
        assertEquals(1, testStats.getHitCount());
        testStats.addtoHitCount();
        assertEquals(2, testStats.getHitCount());
        testStats.addtoHitCount();
        assertEquals(3, testStats.getHitCount());
    }

    @Test
    void testAddToStandCountOnce() {
        testStats.addtoStandCount();
        assertEquals(1, testStats.getStandCount());
    }
    
    @Test
    void testAddToStandCountMultipleTimes() {
        testStats.addtoStandCount();
        assertEquals(1, testStats.getStandCount());
        testStats.addtoStandCount();
        assertEquals(2, testStats.getStandCount());
        testStats.addtoStandCount();
        assertEquals(3, testStats.getStandCount());        
    }

    @Test
    void testAddToTotalDepositedOnce() {
        testStats.addtoTotalDeposited(100);
        assertEquals(100, testStats.getTotalDeposited());
    }

    @Test
    void testAddToTotalDepositedMultipleTimes() {
        testStats.addtoTotalDeposited(100);
        assertEquals(100, testStats.getTotalDeposited());
        testStats.addtoTotalDeposited(230);
        assertEquals(330, testStats.getTotalDeposited());
        testStats.addtoTotalDeposited(320);
        assertEquals(650, testStats.getTotalDeposited());
    }

    @Test
    void testAddToTotalWithdrawnOnce() {
        testStats.addtoTotalWithdrawn(50);
        assertEquals(50, testStats.getTotalWithdrawn());
    }

    @Test
    void testAddToTotalWithdrawnMultipleTimes() {
        testStats.addtoTotalWithdrawn(50);
        assertEquals(50, testStats.getTotalWithdrawn());
        testStats.addtoTotalWithdrawn(70);
        assertEquals(120, testStats.getTotalWithdrawn());
        testStats.addtoTotalWithdrawn(90);
        assertEquals(210, testStats.getTotalWithdrawn());
    }
}
