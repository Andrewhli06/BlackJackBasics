package model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Dictionary;
import java.util.HashMap;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class PlayerTest {
    private Player testPlayer;
    private ArrayList<Chip> testBankroll;
    private HashMap<String, Integer> testChipStacks;
    private ArrayList<Integer> testGetBankrollOutput; 
    private HashMap<String, Integer> testGetChipStacksOutput;
    

    @BeforeEach
    void runBefore() {
        testPlayer = new Player("andrew", 467);
        testBankroll = new ArrayList<Chip>();
        testChipStacks = new HashMap<String, Integer>();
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
        assertEquals(11, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(4, testPlayer.getChipStacks().size());
        assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());
    }

    @Test
    void testDepositOnce() {

    }

    @Test
    void testDepositMultipleTimes() {

    }

    @Test
    void testWithdrawOnce() {

    }

    @Test
    void testWithdrawMultipleTimes() {

    }
}
