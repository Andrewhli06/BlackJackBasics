package model;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class BlackJackGameTest {
    private BlackJackGame testBJG;
    @BeforeEach
    void runBefore() {
        testBJG = new BlackJackGame(3);
    }

    @Test
    void testAddDeckOnce() {
        assertEquals(3, testBJG.getShoe().getShoe().size());
        testBJG.addDeck();
        assertEquals(4, testBJG.getShoe().getShoe().size());
    }

    @Test
    void testAddDeckMultipleTimes() {
        assertEquals(3, testBJG.getShoe().getShoe().size());
        testBJG.addDeck();
        assertEquals(4, testBJG.getShoe().getShoe().size());
        testBJG.addDeck();
        assertEquals(5, testBJG.getShoe().getShoe().size());
        testBJG.addDeck();
        assertEquals(6, testBJG.getShoe().getShoe().size());
    }

    @Test
    void testRemoveDeckOnce() {
        assertEquals(3, testBJG.getShoe().getShoe().size());
        testBJG.removeDeck();
        assertEquals(2, testBJG.getShoe().getShoe().size());
    }

    @Test
    void testRemoveDeckMultipleTimes() {
        assertEquals(3, testBJG.getShoe().getShoe().size());
        testBJG.removeDeck();
        assertEquals(2, testBJG.getShoe().getShoe().size());
        testBJG.removeDeck();
        assertEquals(1, testBJG.getShoe().getShoe().size());
    }
}
