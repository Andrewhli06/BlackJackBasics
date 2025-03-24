package persistence;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import org.junit.jupiter.api.Test;

import model.Card;
import model.GameData;
import model.PlayerData;

// Source: CPSC 210 JsonSerializationDemo Class
public class JsonWriterTest {

    @Test
    void testWriterInvalidFile() {
        try {
            PlayerData data = new PlayerData();
            JsonWriter jw = new JsonWriter("./data/random\0illegalfile.json");
            jw.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // test passes
        }
    }

    @Test
    void testWriterDefaultPlayerData() {
        try {
            PlayerData data = new PlayerData();
            JsonWriter jw = new JsonWriter("./data/testWriterDefaultPlayerData.json");
            jw.open();
            jw.write(data);
            jw.close();

            JsonReader jr = new JsonReader("./data/testWriterDefaultPlayerData.json");
            data = jr.readPlayerData();
            assertEquals(0, data.getHitCount());
            assertEquals(0, data.getStandCount());
            assertEquals(0, data.getTotalDeposited());
            assertEquals(0, data.getTotalWithdrawn());
            assertEquals(0, data.getBankrollValue());
            // assertEquals(0, data.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }

    @Test
    void testWriterGeneralPlayerData() {
        try {
            int testBankroll = 200;
            PlayerData data = new PlayerData();
            data.setHitCount(12);
            data.setStandCount(21);
            data.setTotalDeposited(123);
            data.setTotalWithdrawn(321);
            data.setBankrollValue(testBankroll);
            data.setName("alonso");
            JsonWriter jw = new JsonWriter("./data/testWriterGeneralPlayerData.json");
            jw.open();
            jw.write(data);
            jw.close();

            JsonReader jr = new JsonReader("./data/testWriterGeneralPlayerData.json");
            data = jr.readPlayerData();
            assertEquals(12, data.getHitCount());
            assertEquals(21, data.getStandCount());
            assertEquals(123, data.getTotalDeposited());
            assertEquals(321, data.getTotalWithdrawn());
            assertEquals(testBankroll, data.getBankrollValue());
            // assertEquals(0, data.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }

    @Test
    void testWriterDefaultGameData() {
        try {
            GameData data = new GameData();
            JsonWriter jw = new JsonWriter("./data/testWriterDefaultGameData.json");
            jw.open();
            jw.write(data);
            jw.close();

            JsonReader jr = new JsonReader("./data/testWriterDefaultGameData.json");
            data = jr.readGameData();
            assertTrue(data.getDealerHand().isEmpty());
            assertTrue(data.getPlayerHand().isEmpty());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }

    @SuppressWarnings("method length")
    @Test
    void testWriterGeneralGameData() {
        try {
            ArrayList<Card> testDealerHand = new ArrayList<>();
            ArrayList<Card> testPlayerHand = new ArrayList<>();
            ArrayList<Card> testCurrentCards = new ArrayList<>();
            Card testCard1 = new Card("Hearts", "Q");
            Card testCard2 = new Card("Spades", "A");
            Card testCard3 = new Card("Clubs", "3");
            Card testCard4 = new Card("Diamonds", "J");
            Collections.addAll(testDealerHand, testCard1, testCard2);
            Collections.addAll(testPlayerHand, testCard3, testCard4, testCard2);
            Collections.addAll(testCurrentCards, testCard1, testCard2, testCard3, testCard4);
            GameData data = new GameData();
            data.setDealerHand(testDealerHand);
            data.setPlayerHand(testPlayerHand);
            data.setCombinedShoe(testCurrentCards);
    
            JsonWriter jw = new JsonWriter("./data/testWriterGeneralGameData.json");
            jw.open();
            jw.write(data);
            jw.close();

            JsonReader jr = new JsonReader("./data/testWriterGeneralGameData.json");
            data = jr.readGameData();
            assertTrue(testDealerHand.equals(data.getDealerHand()));
            assertTrue(testPlayerHand.equals(data.getPlayerHand()));
            assertTrue(testCurrentCards.equals(data.getCombinedShoe()));
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }
}
