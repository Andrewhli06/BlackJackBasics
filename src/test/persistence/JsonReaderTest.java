package persistence;

import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.Statistics;

// Source: CPSC 210 JsonSerializationDemo Class
public class JsonReaderTest {

    @Test
    void testReaderInvalidFile() {
        JsonReader jr = new JsonReader("./data/randomIllegalFile.json");
        try {
            Statistics stats = jr.read();
            fail("Should have thrown IOException");
        } catch (IOException e) {
            // test passes
        }
    }

    @Test
    void readDefaultStatistics() {
        JsonReader jr = new JsonReader("./data/testReaderDefaultStatistics.json");
        try {
            Statistics stats = jr.read();
            assertEquals(0, stats.getHitCount());
            assertEquals(0, stats.getStandCount());
            assertEquals(0, stats.getTotalDeposited());
            assertEquals(0, stats.getTotalWithdrawn());
            assertEquals(0, stats.getBankroll());
            // assertEquals(0, stats.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }

    }

    @Test
    void readGeneralStatistics() {
        JsonReader jr = new JsonReader("./data/testReaderGeneralStatistics.json");
        try {
            Statistics stats = jr.read();
            assertEquals(11, stats.getHitCount());
            assertEquals(12, stats.getStandCount());
            assertEquals(13, stats.getTotalDeposited());
            assertEquals(14, stats.getTotalWithdrawn());
            assertEquals(15, stats.getBankroll());
            // assertEquals(0, stats.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }

    }
}
