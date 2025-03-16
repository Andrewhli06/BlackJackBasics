package model;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ChipTest {
    Chip testChip;

    @BeforeEach
    void runBefore() {
        testChip = new Chip(25);
    }

    @Test
    void testConstructor() {
        assertEquals(25, testChip.getValue());
    }

    @Test
    void testOverrideEquals() {
        Chip chip1 = new Chip(25);
        Chip chip2 = null;
        Chip chip3 = new Chip(1);
        Card card = new Card("hearts", "A");
        assertTrue(testChip.equals(chip1));
        assertFalse(testChip.equals(chip2));
        assertFalse(testChip.equals(chip3)); 
        assertFalse(testChip.equals(card));   
    }
}
