package model;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class DeckTest {
    private Deck testDeck;

    @BeforeEach
    void runBefore() {
        testDeck = new Deck();
    }   

    @Test
    void testConstructor() {
        assertEquals(52, testDeck.getCards().size());
    }

    @Test
    void testShuffle() {

    }
}
