package model;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class DealerTest {
    private Dealer testDealer;
    private Shoe testShoe;
    private Player testPlayer;

    @BeforeEach
    void runBefore() {
        testShoe = new Shoe(4);
        testPlayer = new Player("alonso", 25);
        testDealer = new Dealer(testShoe, testPlayer);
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
    void testCombineShoe() {
        testDealer.combineShoe(new Shoe(1));
        assertEquals(52, testDealer.getCombinedShoe().size());
        testDealer.combineShoe(new Shoe(2));
        assertEquals(104, testDealer.getCombinedShoe().size());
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
        assertEquals(207, testDealer.getCombinedShoe().size());
        testDealer.dealToSelf();
        assertEquals(2, testDealer.getHand().size());
        assertEquals(206, testDealer.getCombinedShoe().size());
        testDealer.dealToSelf();
        assertEquals(3, testDealer.getHand().size());
        assertEquals(205, testDealer.getCombinedShoe().size());
        testDealer.resetHand();
        assertEquals(0, testDealer.getHand().size());
        assertEquals(205, testDealer.getCombinedShoe().size());  
    }
}
