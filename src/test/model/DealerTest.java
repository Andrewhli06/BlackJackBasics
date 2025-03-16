package model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class DealerTest {
    private Dealer testDealer;
    private Shoe testShoe;
    private Player testPlayer;
    private PlayerData testPlayerData;
    private GameData testGameData;

    @BeforeEach
    void runBefore() {
        testShoe = new Shoe(4);
        testPlayerData = new PlayerData();
        testGameData = new GameData();
        testPlayer = new Player("alonso", 25, testPlayerData, testGameData);
        testDealer = new Dealer(testShoe, testPlayer, testGameData);
    }

    @Test
    void testConstructor() {
        ArrayList<Card> testHand = new ArrayList<Card>();
        assertEquals(testHand, testDealer.getHand());
        assertEquals(208, testDealer.getCombinedShoe().size());
    }

    @Test
    void testDealtoPlayerOnce() {
        assertEquals(0, testPlayer.getHand().size());
        testDealer.dealToPlayer();
        assertEquals(1, testPlayer.getHand().size());
        assertEquals(207, testDealer.getCombinedShoe().size());
    }

    @Test
    void testDealtoPlayerMultipleTimes() {
        assertEquals(0, testPlayer.getHand().size());
        testDealer.dealToPlayer();
        assertEquals(1, testPlayer.getHand().size());
        assertEquals(207, testDealer.getCombinedShoe().size());
        testDealer.dealToPlayer();
        assertEquals(2, testPlayer.getHand().size());
        assertEquals(206, testDealer.getCombinedShoe().size());
        testDealer.dealToPlayer();
        assertEquals(3, testPlayer.getHand().size());
        assertEquals(205, testDealer.getCombinedShoe().size());
    }

    @Test
    void testDealtoSelfOnce() {
        assertEquals(0, testDealer.getHand().size());
        testDealer.dealToSelf();
        assertEquals(1, testDealer.getHand().size());
        assertEquals(207, testDealer.getCombinedShoe().size());
    }

    @Test
    void testDealtoSelfMultipleTimes() {
        assertEquals(0, testDealer.getHand().size());
        testDealer.dealToSelf();
        assertEquals(1, testDealer.getHand().size());
        assertEquals(207, testDealer.getCombinedShoe().size());
        testDealer.dealToSelf();
        assertEquals(2, testDealer.getHand().size());
        assertEquals(206, testDealer.getCombinedShoe().size());
        testDealer.dealToSelf();
        assertEquals(3, testDealer.getHand().size()); 
        assertEquals(205, testDealer.getCombinedShoe().size());  
    }

    @Test
    void testResetHand() {
        assertEquals(0, testDealer.getHand().size());
        testDealer.dealToSelf();
        assertEquals(1, testDealer.getHand().size());
        assertEquals(207, testDealer.getCombinedShoe().size());
        testDealer.resetHand();
        assertEquals(0, testDealer.getHand().size());
        assertEquals(207, testDealer.getCombinedShoe().size());

        testDealer.dealToSelf();
        assertEquals(1, testDealer.getHand().size());
        assertEquals(206, testDealer.getCombinedShoe().size());
        testDealer.dealToSelf();
        assertEquals(2, testDealer.getHand().size());
        assertEquals(205, testDealer.getCombinedShoe().size());
        testDealer.dealToSelf();
        assertEquals(3, testDealer.getHand().size());
        assertEquals(204, testDealer.getCombinedShoe().size());
        testDealer.resetHand();
        assertEquals(0, testDealer.getHand().size());
        assertEquals(204, testDealer.getCombinedShoe().size());  
    }

    @Test
    void testGetTotalHandBlackJackValue() {
        Card c1 = new Card("Spades", "3");
        Card c2 = new Card("Hearts", "K");
        Card c3 = new Card("Clubs", "4");
        Card c4 = new Card("Diamonds", "J");
        Collections.addAll(testDealer.getHand(), c1, c2, c3);
        assertEquals(17, testDealer.getTotalHandBlackJackValue());
        testDealer.resetHand();
        assertEquals(0, testDealer.getTotalHandBlackJackValue());
        Collections.addAll(testDealer.getHand(), c2, c4);
        assertEquals(20, testDealer.getTotalHandBlackJackValue());
    }

    @Test
    void testGetHandFaceValues() {
        Card c1 = new Card("Spades", "5");
        Card c2 = new Card("Clubs", "A");
        Card c3 = new Card("Hearts", "Q");
        ArrayList<String> testOutput = new ArrayList<String>();
        Collections.addAll(testOutput, "5", "A", "Q");
        Collections.addAll(testDealer.getHand(), c1, c2, c3);
        assertEquals(testOutput, testDealer.getHandFaceValues());
        testDealer.resetHand();
        testOutput = new ArrayList<String>();
        assertEquals(testOutput, testDealer.getHandFaceValues());

        
    }
}
