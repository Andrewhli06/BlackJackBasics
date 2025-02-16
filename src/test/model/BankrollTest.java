package model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class BankrollTest {
    private Bankroll testBankroll;

    @BeforeEach
    void runBefore() {
        testBankroll = new Bankroll();
    }

    @Test
    void testConstructor() {
        assertTrue(testBankroll.getChips().isEmpty());
        assertTrue(testBankroll.getChipValues().isEmpty());
    }

    @Test
    void testAddChipOnce() {
        ArrayList<Chip> testBankrollOutput = new ArrayList<Chip>();
        testBankrollOutput.add(new Chip(25));
        ArrayList<Integer> testBankrollValues = new ArrayList<Integer>();
        testBankrollValues.add(25);
        testBankroll.addChip(new Chip(25));
        assertEquals(1, testBankroll.getChips().size());
        assertEquals(testBankrollOutput, testBankroll.getChips());
        assertEquals(testBankrollValues, testBankroll.getChipValues());
    }

    @Test
    void testAddChipMultipleTimes() {
        Chip c1 = new Chip(25);
        Chip c2 = new Chip(100);
        Chip c3 = new Chip(1);
        Chip c4 = new Chip(1000);
        ArrayList<Chip> testBankrollOutput = new ArrayList<Chip>();
        Collections.addAll(testBankrollOutput, c1, c2, c3, c4);
        ArrayList<Integer> testBankrollValues = new ArrayList<Integer>();
        Collections.addAll(testBankrollValues, 25, 100, 1, 1000);
        testBankroll.addChip(c1);
        testBankroll.addChip(c2);
        testBankroll.addChip(c3);
        testBankroll.addChip(c4);
        assertEquals(4, testBankroll.getChips().size());
        assertEquals(testBankrollOutput, testBankroll.getChips());
        assertEquals(testBankrollValues, testBankroll.getChipValues());

    }

    @Test
    void testRemoveChipOnce() {

    }

    @Test
    void testRemoveChipMultipleTimes() {

    }
}
