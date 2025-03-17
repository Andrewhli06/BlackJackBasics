package model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class GameDataTest {
    private GameData testGameData;
    private Card testCard1;
    private Card testCard2;
    private Card testCard3;

    @BeforeEach
    void runBefore() {
        testGameData = new GameData();
        testCard1 = new Card("Hearts", "A");
        testCard2 = new Card("Spades", "9");
        testCard3 = new Card("Clubs", "3");
        assertTrue(testGameData.getPlayerHand().isEmpty());
        assertTrue(testGameData.getDealerHand().isEmpty());
    }

    @Test
    void testAddCardToPlayerHandOnce() {
        ArrayList<Card> testOutput = new ArrayList<>();
        testOutput.add(testCard1);
        testGameData.addCardToPlayerHand(testCard1);
        assertEquals(1, testGameData.getPlayerHand().size());
        assertEquals(testOutput, testGameData.getPlayerHand());
    }

    @Test
    void testAddCardToPlayerHandMultipleTimes() {
        ArrayList<Card> testOutput = new ArrayList<>();
        Collections.addAll(testOutput, testCard1, testCard2, testCard3);

        testGameData.addCardToPlayerHand(testCard1);
        assertEquals(1, testGameData.getPlayerHand().size());
        testGameData.addCardToPlayerHand(testCard2);
        assertEquals(2, testGameData.getPlayerHand().size());
        testGameData.addCardToPlayerHand(testCard3);
        assertEquals(3, testGameData.getPlayerHand().size());
        assertEquals(testOutput, testGameData.getPlayerHand());
    }

    @Test
    void testAddCardToDealerHandOnce() {
        ArrayList<Card> testOutput = new ArrayList<>();
        testOutput.add(testCard1);
        testGameData.addCardToDealerHand(testCard1);
        assertEquals(1, testGameData.getDealerHand().size());
        assertEquals(testOutput, testGameData.getDealerHand());
    }

    @Test
    void testAddCardToDealerHandMultipleTimes() {
        ArrayList<Card> testOutput = new ArrayList<>();
        Collections.addAll(testOutput, testCard1, testCard2, testCard3);

        testGameData.addCardToDealerHand(testCard1);
        assertEquals(1, testGameData.getDealerHand().size());
        testGameData.addCardToDealerHand(testCard2);
        assertEquals(2, testGameData.getDealerHand().size());
        testGameData.addCardToDealerHand(testCard3);
        assertEquals(3, testGameData.getDealerHand().size());
        assertEquals(testOutput, testGameData.getDealerHand());
    }

    @Test
    void testResetPlayerHand() {
        assertTrue(testGameData.getPlayerHand().isEmpty());
        testGameData.addCardToPlayerHand(testCard1);
        assertEquals(1, testGameData.getPlayerHand().size());
        testGameData.resetPlayerHand();
        assertTrue(testGameData.getPlayerHand().isEmpty());
    }

    @Test
    void testResetDealerHand() {
        assertTrue(testGameData.getDealerHand().isEmpty());
        testGameData.addCardToDealerHand(testCard1);
        assertEquals(1, testGameData.getDealerHand().size());
        testGameData.resetDealerHand();
        assertTrue(testGameData.getDealerHand().isEmpty());
    }
}
