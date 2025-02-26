package model;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class CardTest {
    private Card testCard1;
    private Card testCard2;
    private Card testCard3;
    private Card testCard4;

    @BeforeEach
    void runBefore() {
        testCard1 = new Card("Spades", "A");
        testCard2 = new Card("Hearts", "K");
        testCard3 = new Card("Diamonds", "3");
        testCard4 = new Card("Clubs", "Q");
    }

    @Test
    void testConstructor() {
        assertEquals("Spades", testCard1.getSuit());
        assertEquals("A", testCard1.getFaceValue());

        // test Ace later due to choice complications
        assertEquals(10, testCard2.getBlackJackValue());
        assertEquals(3, testCard3.getBlackJackValue());
        assertEquals(10, testCard4.getBlackJackValue());
    }
}
