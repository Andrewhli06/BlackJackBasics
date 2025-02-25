package model;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class DealerTest {
    private Dealer testDealer;
    private Shoe testShoe;

    @BeforeEach
    void runBefore() {
        testShoe = new Shoe(4);
        testDealer = new Dealer(testShoe);
    }

    @Test
    void testConstructor() {
        ArrayList<Card> testHand = new ArrayList<Card>();
        assertEquals(testHand, testDealer.getHand());
        assertEquals(208, testDealer.getCombinedShoe().size());
    }
}
