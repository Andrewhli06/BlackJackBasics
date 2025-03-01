package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

import model.Statistics;

// TODO: switch all comments to fit this application
// Represents a reader that reads workroom from JSON data stored in file
// Source: CPSC 210 JsonSerializationDemo
//         Frameworks largely modified for this application
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads player data from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Statistics read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseStatistics(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses player data from JSON object and returns it
    private Statistics parseStatistics(JSONObject jsonObject) {
        Statistics stats = new Statistics();
        updateStatistics(stats, jsonObject);
        return stats;
    }

    // MODIFIES: stats
    // EFFECTS: adds all read player data to stats
    private void updateStatistics(Statistics stats, JSONObject jsonObject) {
        stats.setHitCount(jsonObject.getInt("hitCount"));
        stats.setStandCount(jsonObject.getInt("standCount"));
        stats.setTotalDeposited(jsonObject.getInt("totalDeposited"));
        stats.setTotalWithdrawn(jsonObject.getInt("totalWithdrawn"));
        stats.setBankroll(jsonObject.getInt("bankroll"));
    }
}

