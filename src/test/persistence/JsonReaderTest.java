package persistence;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import org.junit.jupiter.api.Test;

import model.Card;
import model.Chip;
import model.GameData;
import model.PlayerData;

// Source: CPSC 210 JsonSerializationDemo Class
public class JsonReaderTest {

    @Test
    void testReaderInvalidFile() {
        JsonReader jr = new JsonReader("./data/randomIllegalFile.json");
        try {
            PlayerData data = jr.readPlayerData();
            fail("Should have thrown IOException");
        } catch (IOException e) {
            // test passes
        }
    }

    @Test
    void testReaderDefaultPlayerData() {
        JsonReader jr = new JsonReader("./data/testReaderDefaultPlayerData.json");
        try {
            PlayerData data = jr.readPlayerData();
            ArrayList<Chip> testParseOutput = new ArrayList<>();
            assertEquals("user", data.getName());
            assertEquals(0, data.getHitCount());
            assertEquals(0, data.getStandCount());
            assertEquals(0, data.getTotalDeposited());
            assertEquals(0, data.getTotalWithdrawn());
            assertEquals(0, data.getBankrollValue());
            assertEquals(testParseOutput, data.getBankrollChips());
            // assertEquals(0, data.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }

    }

    @Test
    void testReaderGeneralPlayerData() {
        JsonReader jr = new JsonReader("./data/testReaderGeneralPlayerData.json");
        try {
            PlayerData data = jr.readPlayerData();
            ArrayList<Chip> testParseOutput = new ArrayList<>();
            Collections.addAll(testParseOutput, new Chip(1), new Chip(25), new Chip(100));
            assertEquals("alonso", data.getName());
            assertEquals(11, data.getHitCount());
            assertEquals(12, data.getStandCount());
            assertEquals(13, data.getTotalDeposited());
            assertEquals(14, data.getTotalWithdrawn());
            assertEquals(15, data.getBankrollValue());
            assertEquals(testParseOutput, data.getBankrollChips());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }

    }

    @Test
    void testReaderDefaultGameData() {
        JsonReader jr = new JsonReader("./data/testReaderDefaultGameData.json");
        try {
            GameData data = jr.readGameData();
            ArrayList<Card> testParseOutput = new ArrayList<>();
            assertEquals(testParseOutput, data.getDealerHand());
            assertEquals(testParseOutput, data.getDealerHand());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }

    @Test
    void testReaderGeneralGameData() {
        JsonReader jr = new JsonReader("./data/testReaderGeneralGameData.json");
        try {
            GameData data = jr.readGameData();
            Card testCard1 = new Card("Hearts", "A");
            Card testCard2 = new Card("Diamonds", "K");
            Card testCard3 = new Card("Clubs", "3");
            Card testCard4 = new Card("Spades", "2");
            ArrayList<Card> testDealerParse = new ArrayList<>();
            ArrayList<Card> testPlayerParse = new ArrayList<>();
            ArrayList<Card> testCurrentCards = new ArrayList<>();
            Collections.addAll(testDealerParse, testCard1, testCard2);
            Collections.addAll(testPlayerParse, testCard3, testCard4);
            Collections.addAll(testCurrentCards, testCard1, testCard2, testCard3, testCard4);
            assertTrue(testDealerParse.equals(data.getDealerHand()));
            assertEquals(testPlayerParse, data.getPlayerHand());
            assertEquals(testCurrentCards, data.getCombinedShoe());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }
}
