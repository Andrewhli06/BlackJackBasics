package persistence;

import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;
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
            // assertEquals(0, stats.getTotalEarnings());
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
            // assertEquals(0, stats.getTotalEarnings());
        } catch (IOException e) {
            fail("Exception should not be thrown");
        }
    }
}
