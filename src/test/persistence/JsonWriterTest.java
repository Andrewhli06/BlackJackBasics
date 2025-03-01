package persistence;

import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import model.Statistics;

// Source: CPSC 210 JsonSerializationDemo Class
public class JsonWriterTest {

    @Test
    void testWriterInvalidFile() {
        try {
            Statistics stats = new Statistics();
            JsonWriter jw = new JsonWriter("./data/random\0illegalfile.json");
            jw.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // test passes
        }
    }

    @Test
    void testWriterDefaultStatistics() {
        try {
            Statistics stats = new Statistics();
            JsonWriter jw = new JsonWriter("./data/testWriterDefaultStatistics.json");
            jw.open();
            jw.write(stats);
            jw.close();

            JsonReader jr = new JsonReader("./data/testWriterDefaultStatistics.json");
            stats = jr.read();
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
    void testWriterGeneralStatistics() {
        try {
            int testBankroll = 200;
            Statistics stats = new Statistics();
            stats.setHitCount(12);
            stats.setStandCount(21);
            stats.setTotalDeposited(123);
            stats.setTotalWithdrawn(321);
            stats.setBankroll(testBankroll);
            JsonWriter jw = new JsonWriter("./data/testWriterGeneralStatistics.json");
            jw.open();
            jw.write(stats);
            jw.close();

            JsonReader jr = new JsonReader("./data/testWriterGeneralStatistics.json");
            stats = jr.read();
            assertEquals(12, stats.getHitCount());
            assertEquals(21, stats.getStandCount());
            assertEquals(123, stats.getTotalDeposited());
            assertEquals(321, stats.getTotalWithdrawn());
            assertEquals(testBankroll, stats.getBankroll());
            // assertEquals(0, stats.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }
}
