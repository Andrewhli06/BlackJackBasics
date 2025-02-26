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
        Chip c1 = new Chip(25);
        ArrayList<Chip> testBankrollOutput = new ArrayList<Chip>();
        testBankrollOutput.add(c1);
        ArrayList<Integer> testBankrollValues = new ArrayList<Integer>();
        testBankrollValues.add(25);
        testBankroll.addChip(c1);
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
        Chip c1 = new Chip(500);
        ArrayList<Chip> testBankrollOutput = new ArrayList<Chip>();
        testBankrollOutput.add(c1);
        ArrayList<Integer> testBankrollValues = new ArrayList<Integer>();
        testBankrollValues.add(500);
        testBankroll.addChip(c1);
        assertEquals(1, testBankroll.getChips().size());
        assertEquals(testBankrollOutput, testBankroll.getChips());
        assertEquals(testBankrollValues, testBankroll.getChipValues());

        testBankroll.removeChip(c1);
        assertTrue(testBankroll.getChips().isEmpty());
        assertTrue(testBankroll.getChipValues().isEmpty());
    }

    @SuppressWarnings("methodlength")
    @Test
    void testRemoveChipMultipleTimes() {
        Chip c1 = new Chip(5);
        Chip c2 = new Chip(500);
        Chip c3 = new Chip(1);
        Chip c4 = new Chip(25);
        ArrayList<Chip> testBankrollOutput = new ArrayList<Chip>();
        Collections.addAll(testBankrollOutput, c1, c2, c3, c4);
        ArrayList<Integer> testBankrollValues = new ArrayList<Integer>();
        Collections.addAll(testBankrollValues, 5, 500, 1, 25);
        testBankroll.addChip(c1);
        testBankroll.addChip(c2);
        testBankroll.addChip(c3);
        testBankroll.addChip(c4);
        assertEquals(4, testBankroll.getChips().size());
        assertEquals(testBankrollOutput, testBankroll.getChips());
        assertEquals(testBankrollValues, testBankroll.getChipValues());

        testBankroll.removeChip(c3);
        assertEquals(3, testBankroll.getChips().size());
        testBankrollOutput.remove(c3);
        testBankrollValues.remove(Integer.valueOf(1));
        assertEquals(testBankrollOutput, testBankroll.getChips());
        assertEquals(testBankrollValues, testBankroll.getChipValues());

        testBankroll.removeChip(c2);
        assertEquals(2, testBankroll.getChips().size());
        testBankrollOutput.remove(c2);
        testBankrollValues.remove(Integer.valueOf(500));
        assertEquals(testBankrollOutput, testBankroll.getChips());
        assertEquals(testBankrollValues, testBankroll.getChipValues());

        testBankroll.removeChip(c4);
        assertEquals(1, testBankroll.getChips().size());
        testBankrollOutput.remove(c4);
        testBankrollValues.remove(Integer.valueOf(25));
        assertEquals(testBankrollOutput, testBankroll.getChips());
        assertEquals(testBankrollValues, testBankroll.getChipValues());

    }
}
