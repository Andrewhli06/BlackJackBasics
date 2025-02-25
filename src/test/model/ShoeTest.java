package model;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;

import org.junit.jupiter.api.BeforeEach;

public class ShoeTest {
    private Shoe testShoe;

    @BeforeEach
    void runBefore() {
        testShoe = new Shoe(4);
    }

    @Test
    void testConstructor() {
        assertEquals(4, testShoe.getDecks().size());
    }

    @Test
    void testAddDeckOnce() {
        testShoe.addDeck();
        assertEquals(5, testShoe.getDecks().size());
    }

    @Test
    void testAddDeckMultipleTimes() {
        testShoe.addDeck();
        assertEquals(5, testShoe.getDecks().size());
        testShoe.addDeck();
        assertEquals(6, testShoe.getDecks().size());
    }

    @Test
    void testRemoveDeckOnce() {
        testShoe.removeDeck();
        assertEquals(3, testShoe.getDecks().size());
    }

    @Test
    void testRemoveDeckMultipleTimes() {
        testShoe.removeDeck();
        assertEquals(3, testShoe.getDecks().size());
        testShoe.removeDeck();
        assertEquals(2, testShoe.getDecks().size());
        
    }

}
