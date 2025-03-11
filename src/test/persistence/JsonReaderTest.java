package persistence;

import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.PlayerData;

// Source: CPSC 210 JsonSerializationDemo Class
public class JsonReaderTest {

    @Test
    void testReaderInvalidFile() {
        JsonReader jr = new JsonReader("./data/randomIllegalFile.json");
        try {
            PlayerData data = jr.read();
            fail("Should have thrown IOException");
        } catch (IOException e) {
            // test passes
        }
    }

    @Test
    void readDefaultPlayerData() {
        JsonReader jr = new JsonReader("./data/testReaderDefaultPlayerData.json");
        try {
            PlayerData data = jr.read();
            assertEquals(0, data.getHitCount());
            assertEquals(0, data.getStandCount());
            assertEquals(0, data.getTotalDeposited());
            assertEquals(0, data.getTotalWithdrawn());
            assertEquals(0, data.getBankrollValue());
            // assertEquals(0, stats.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }

    }

    @Test
    void readGeneralPlayerData() {
        JsonReader jr = new JsonReader("./data/testReaderGeneralPlayerData.json");
        try {
            PlayerData data = jr.read();
            assertEquals(11, data.getHitCount());
            assertEquals(12, data.getStandCount());
            assertEquals(13, data.getTotalDeposited());
            assertEquals(14, data.getTotalWithdrawn());
            assertEquals(15, data.getBankrollValue());
            // assertEquals(0, stats.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }

    }
}
