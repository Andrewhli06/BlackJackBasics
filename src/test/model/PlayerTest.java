package model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

class PlayerTest {
    private Player testPlayer;
    private ArrayList<Chip> testBankroll;
    private ArrayList<Integer> testGetBankrollOutput;
    private HashMap<String, Integer> testGetChipStacksOutput;

    @BeforeEach
    void runBefore() {
        testPlayer = new Player("andrew", 467);
        testBankroll = new ArrayList<Chip>();
        for (int i = 0; i < 4; i++) {
            testBankroll.add(new Chip(100));
        }
        for (int i = 0; i < 2; i++) {
            testBankroll.add(new Chip(25));
        }
        for (int i = 0; i < 3; i++) {
            testBankroll.add(new Chip(5));
        }
        for (int i = 0; i < 2; i++) {
            testBankroll.add(new Chip(1));
        }
        testGetBankrollOutput = new ArrayList<>();
        Collections.addAll(testGetBankrollOutput, 100, 100, 100, 100, 25, 25, 5, 5, 5, 1, 1);
        testGetChipStacksOutput = new HashMap<>();
        testGetChipStacksOutput.put("black", 4);
        testGetChipStacksOutput.put("green", 2);
        testGetChipStacksOutput.put("red", 3);
        testGetChipStacksOutput.put("white", 2);
    }

    @Test
    void testConstructor() {
        assertEquals("andrew", testPlayer.getName());
        assertEquals(0, testPlayer.getHitCount());
        assertEquals(0, testPlayer.getStandCount());
        assertEquals(467, testPlayer.getTotalDeposited());
        assertEquals(0, testPlayer.getTotalWithdrawn());
        assertEquals(0, testPlayer.getTotalEarnings());
        assertEquals("idle", testPlayer.getStance());
        assertTrue(testPlayer.getHand().isEmpty());
        assertEquals(11, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        assertEquals(4, testPlayer.getChipStacks().size());
        assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());
    }

    @Test
    void testDepositOnce() {
        assertEquals(467, testPlayer.getTotalDeposited());
        testPlayer.deposit(33);
        Collections.addAll(testGetBankrollOutput, 25, 5, 1, 1, 1);
        // testGetChipStacksOutput.merge("green", 1, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("red", 1, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("white", 3, (a, b) -> a + b);
        assertEquals(500, testPlayer.getTotalDeposited());
        assertEquals(16, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        // assertEquals(4, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());
    }

    @Test
    void testDepositMultipleTimes() {
        assertEquals(467, testPlayer.getTotalDeposited());
        testPlayer.deposit(83);
        Collections.addAll(testGetBankrollOutput, 25, 25, 25, 5, 1, 1, 1);
        // testGetChipStacksOutput.merge("green", 3, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("red", 1, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("white", 3, (a, b) -> a + b);
        assertEquals(550, testPlayer.getTotalDeposited());
        assertEquals(18, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        // assertEquals(4, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());

        testPlayer.deposit(1500);
        Collections.addAll(testGetBankrollOutput, 1000, 500);
        // testGetChipStacksOutput.put("maroon", 1);
        // testGetChipStacksOutput.put("purple", 1);
        assertEquals(2050, testPlayer.getTotalDeposited());
        assertEquals(20, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        // assertEquals(6, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());

        testPlayer.deposit(4);
        Collections.addAll(testGetBankrollOutput, 1, 1, 1, 1);
        // testGetChipStacksOutput.merge("white", 4, (a, b) -> a + b);
        assertEquals(2054, testPlayer.getTotalDeposited());
        assertEquals(24, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        // assertEquals(6, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());
    }

    @Test
    void testManualWithdrawOnceSimple() {
        assertEquals(0, testPlayer.getTotalWithdrawn());
        testPlayer.manualWithdraw(100);
        testGetBankrollOutput.remove(0);
        assertEquals(10, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
    }

    @Test
    void testManualWithdrawMultipleTimesSimple() {
        assertEquals(0, testPlayer.getTotalWithdrawn());
        testPlayer.manualWithdraw(200);
        testGetBankrollOutput.subList(0, 2).clear();
        assertEquals(9, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        testPlayer.manualWithdraw(250);
        testGetBankrollOutput.subList(0, 4).clear();
        assertEquals(5, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        testPlayer.manualWithdraw(17);
        testGetBankrollOutput.removeAll(testGetBankrollOutput);
        assertTrue(testPlayer.getBankroll(testBankroll).isEmpty());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
    }

    @Test
    void testManualWithdrawOnceComplex() {
        assertEquals(0, testPlayer.getTotalWithdrawn());
        testPlayer.manualWithdraw(105);
        testGetBankrollOutput.remove(0);
        testGetBankrollOutput.remove(6);
        assertEquals(9, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
    }

    @Test
    void testManualWithdrawMultipleTimesComplex() {
        assertEquals(0, testPlayer.getTotalWithdrawn());
        testPlayer.manualWithdraw(125);
        testGetBankrollOutput.remove(0);
        testGetBankrollOutput.remove(4);
        assertEquals(9, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
        testPlayer.manualWithdraw(102);
        testGetBankrollOutput.remove(0);
        testGetBankrollOutput.remove(7);
        testGetBankrollOutput.remove(8);
        assertEquals(6, testPlayer.getBankroll(testBankroll).size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll(testBankroll));
    }

    @Test
    void testGetBankRoll() {
        Chip tc1 = new Chip(1);
        Chip tc2 = new Chip(2);
        Chip tc3 = new Chip(3);
        ArrayList<Chip> testBankroll = new ArrayList<Chip>();
        Collections.addAll(testBankroll, tc1, tc2, tc3);
        ArrayList<Integer> testResult = new ArrayList<Integer>();
        assertEquals(testResult, testPlayer.getBankroll(testBankroll));
        
    }
}
