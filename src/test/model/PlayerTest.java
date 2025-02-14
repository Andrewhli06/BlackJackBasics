package model;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class PlayerTest {
    private Player testPlayer;
    private ArrayList<Chip> testBankroll;
    private Dictionary<String, Integer> testChipStacks;
    

    @BeforeEach
    void runBefore() {
        testPlayer = new Player("andrew", 467);
        testBankroll = new ArrayList<Chip>();
        testChipStacks = new Hashtable<>();
    }

    @Test
    void testConstructor() {

    }

    @Test
    void testDepositOnce() {

    }

    @Test
    void testDepositMultipleTimes() {

    }

    @Test
    void testWithdrawOnce() {

    }

    @Test
    void testWithdrawMultipleTimes() {

    }
}
