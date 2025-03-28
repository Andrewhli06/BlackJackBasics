package model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

class PlayerTest {
    private Player testPlayer;
    private PlayerData testPlayerData;
    private ArrayList<Integer> testGetBankrollOutput;
    private HashMap<String, Integer> testGetChipStacksOutput;
    private GameData testGameData;

    @BeforeEach
    void runBefore() {
        testPlayerData = new PlayerData();
        testGameData = new GameData();
        testPlayer = new Player("andrew", 467, testPlayerData, testGameData);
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
        assertTrue(testPlayer.getHand().isEmpty());
        assertEquals(11, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(467, testPlayer.getBankrollTotal());
        // assertEquals(4, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());
    }

    @Test
    void testDepositOnce() {
        testPlayer.deposit(33);
        Collections.addAll(testGetBankrollOutput, 25, 5, 1, 1, 1);
        // testGetChipStacksOutput.merge("green", 1, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("red", 1, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("white", 3, (a, b) -> a + b);
        assertEquals(16, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(500, testPlayer.getBankrollTotal());
        // assertEquals(4, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());
    }

    @Test
    void testDepositMultipleTimes() {
        testPlayer.deposit(83);
        Collections.addAll(testGetBankrollOutput, 25, 25, 25, 5, 1, 1, 1);
        // testGetChipStacksOutput.merge("green", 3, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("red", 1, (a, b) -> a + b);
        // testGetChipStacksOutput.merge("white", 3, (a, b) -> a + b);
        assertEquals(18, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(550, testPlayer.getBankrollTotal());
        // assertEquals(4, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());

        testPlayer.deposit(1500);
        Collections.addAll(testGetBankrollOutput, 1000, 500);
        // testGetChipStacksOutput.put("maroon", 1);
        // testGetChipStacksOutput.put("purple", 1);
        assertEquals(20, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(2050, testPlayer.getBankrollTotal());
        // assertEquals(6, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());

        testPlayer.deposit(4);
        Collections.addAll(testGetBankrollOutput, 1, 1, 1, 1);
        // testGetChipStacksOutput.merge("white", 4, (a, b) -> a + b);
        assertEquals(24, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(2054, testPlayer.getBankrollTotal());
        // assertEquals(6, testPlayer.getChipStacks().size());
        // assertEquals(testGetChipStacksOutput, testPlayer.getChipStacks());
    }

    @Test
    void testManualWithdrawOnceSimple() {
        testPlayer.manualWithdraw(100);
        testGetBankrollOutput.remove(0);
        assertEquals(10, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(367, testPlayer.getBankrollTotal());
    }

    @Test
    void testManualWithdrawMultipleTimesSimple() {
        testPlayer.manualWithdraw(200);
        testGetBankrollOutput.subList(0, 2).clear();
        assertEquals(9, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(267, testPlayer.getBankrollTotal());
        testPlayer.manualWithdraw(250);
        testGetBankrollOutput.subList(0, 4).clear();
        assertEquals(5, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(17, testPlayer.getBankrollTotal());
        testPlayer.manualWithdraw(17);
        testGetBankrollOutput.removeAll(testGetBankrollOutput);
        assertTrue(testPlayer.getBankroll().isEmpty());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(0, testPlayer.getBankrollTotal());
    }

    @Test
    void testManualWithdrawOnceComplex() {
        testPlayer.manualWithdraw(105);
        testGetBankrollOutput.remove(0);
        testGetBankrollOutput.remove(6);
        assertEquals(9, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(362, testPlayer.getBankrollTotal());
    }

    @Test
    void testManualWithdrawMultipleTimesComplex() {
        testPlayer.manualWithdraw(125);
        testGetBankrollOutput.remove(0);
        testGetBankrollOutput.remove(4);
        assertEquals(9, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(342, testPlayer.getBankrollTotal());
        testPlayer.manualWithdraw(102);
        testGetBankrollOutput.remove(0);
        testGetBankrollOutput.subList(6, 8).clear();
        assertEquals(6, testPlayer.getBankroll().size());
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        assertEquals(240, testPlayer.getBankrollTotal());
    }

    @Test
    void testGetBankRoll() {
        assertEquals(testGetBankrollOutput, testPlayer.getBankroll());
        // TODO: should also test get bankroll after deposit and withdraw
    }

    @Test 
    void testSetBetSize() {
        assertEquals(0, testPlayer.getBetSize());
        testPlayer.setBetSize(100);
        assertEquals(100, testPlayer.getBetSize());
        testPlayer.setBetSize(10);
        assertEquals(10, testPlayer.getBetSize());
    }

    @Test
    void testAddCardToHandOnce() {
        Card c1 = new Card("Spades", "A");
        assertEquals(0, testPlayer.getHand().size());
        testPlayer.addCardToHand(c1);
        assertEquals(1, testPlayer.getHand().size());
    }

    @Test
    void testAddCardToHandMultipleTimes() {
        Card c1 = new Card("Spades", "A");
        Card c2 = new Card("Hearts", "Q");
        Card c3 = new Card("Diamonds", "K");
        assertEquals(0, testPlayer.getHand().size());
        testPlayer.addCardToHand(c1);
        assertEquals(1, testPlayer.getHand().size());
        testPlayer.addCardToHand(c2);
        assertEquals(2, testPlayer.getHand().size());
        testPlayer.addCardToHand(c3);
        assertEquals(3, testPlayer.getHand().size());
    }

    @Test
    void testResetHand() {
        Card c1 = new Card("Spades", "A");
        Card c2 = new Card("Hearts", "Q");
        Card c3 = new Card("Diamonds", "K");
        assertEquals(0, testPlayer.getHand().size());
        testPlayer.addCardToHand(c1);
        assertEquals(1, testPlayer.getHand().size());
        testPlayer.resetHand();
        assertEquals(0, testPlayer.getHand().size());

        testPlayer.addCardToHand(c1);
        assertEquals(1, testPlayer.getHand().size());
        testPlayer.addCardToHand(c2);
        assertEquals(2, testPlayer.getHand().size());
        testPlayer.addCardToHand(c3);
        assertEquals(3, testPlayer.getHand().size());

        testPlayer.resetHand();
        assertEquals(0, testPlayer.getHand().size());
    }

    @Test
    void testGetHandFaceValues() {
        Card c1 = new Card("Hearts", "K");
        Card c2 = new Card("Spades", "2");
        Card c3 = new Card("Diamonds", "5");
        ArrayList<String> testOutput = new ArrayList<String>();
        Collections.addAll(testOutput, "K", "2", "5");
        testPlayer.addCardToHand(c1);
        testPlayer.addCardToHand(c2);
        testPlayer.addCardToHand(c3);
        assertEquals(testOutput, testPlayer.getHandFaceValues());
        testPlayer.resetHand();
        testOutput = new ArrayList<String>();
        assertEquals(testOutput, testPlayer.getHandFaceValues());
    }

    @Test
    void testGetTotalHandValue() {
        Card c1 = new Card("Spades", "Q");
        Card c2 = new Card("Clubs", "3");
        Card c3 = new Card("Hearts", "8");
        testPlayer.addCardToHand(c1);
        testPlayer.addCardToHand(c2);
        testPlayer.addCardToHand(c3);
        assertEquals(21, testPlayer.getTotalHandValue());
        testPlayer.resetHand();
        assertEquals(0, testPlayer.getTotalHandValue());
    }

    @Test
    void testHitOnce() {
        assertEquals(0, testPlayer.getData().getHitCount());
        testPlayer.hit();
        assertEquals(1, testPlayer.getData().getHitCount());
    }

    @Test
    void testHitMultipleTimes() {
        assertEquals(0, testPlayer.getData().getHitCount());
        testPlayer.hit();
        assertEquals(1, testPlayer.getData().getHitCount());
        testPlayer.hit();
        assertEquals(2, testPlayer.getData().getHitCount());
        testPlayer.hit();
        assertEquals(3, testPlayer.getData().getHitCount());
    }

    @Test
    void testStandOnce() {
        assertEquals(0, testPlayer.getData().getStandCount());
        testPlayer.stand();
        assertEquals(1, testPlayer.getData().getStandCount());
    }

    @Test
    void testStandMultipleTimes() {
        assertEquals(0, testPlayer.getData().getStandCount());
        testPlayer.stand();
        assertEquals(1, testPlayer.getData().getStandCount());
        testPlayer.stand();
        assertEquals(2, testPlayer.getData().getStandCount());
        testPlayer.stand();
        assertEquals(3, testPlayer.getData().getStandCount());
    }

    @Test
    void testSort() {
        testPlayer.manualWithdraw(467);
        ArrayList<Integer> sortedValues = new ArrayList<Integer>();
        testPlayer.deposit(12);
        ArrayList<Chip> oldChips = testPlayer.getData().getBankrollChips();
        testPlayer.sort();
        assertEquals(oldChips, testPlayer.getData().getBankrollChips());
        testPlayer.deposit(13);
        testPlayer.sort();
        Collections.addAll(sortedValues, 5, 5, 5, 5, 1, 1, 1, 1, 1);
        assertEquals(sortedValues, testPlayer.getData().getBankrollChipValues());
    }
}
