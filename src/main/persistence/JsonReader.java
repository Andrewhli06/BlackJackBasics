package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.json.*;

import model.Card;
import model.Chip;
import model.GameData;
import model.PlayerData;

// Represents a reader that reads workroom from JSON data stored in file
// Source: CPSC 210 JsonSerializationDemo
//         Frameworks largely modified for this application
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads game data from file and returns it;
    // throws IOException if an error occurs reading data from file
    public GameData readGameData() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseGameData(jsonObject);
    }

    // EFFECTS: reads player data from file and returns it;
    // throws IOException if an error occurs reading data from file
    public PlayerData readPlayerData() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsePlayerData(jsonObject);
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
    private PlayerData parsePlayerData(JSONObject jsonObject) {
        PlayerData data = new PlayerData();
        updatePlayerData(data, jsonObject);
        return data;
    }

    // EFFECTS: parses game data from JSON object and returns it
    private GameData parseGameData(JSONObject jsonObject) {
        GameData data = new GameData();
        updateGameData(data, jsonObject);
        return data;
    }

    // MODIFIES: data
    // EFFECTS: adds all read game data to data
    private void updateGameData(GameData data, JSONObject jsonObject) {
        ArrayList<Card> dealerHand = parseJsonCards(jsonObject.getJSONArray("dealer's hand"));
        ArrayList<Card> playerHand = parseJsonCards(jsonObject.getJSONArray("player's hand"));
        ArrayList<Card> currentCards = parseJsonCards(jsonObject.getJSONArray("cards in shoe"));
        data.setDealerHand(dealerHand);
        data.setPlayerHand(playerHand);
        data.setCombinedShoe(currentCards);
    }

    // EFFECTS: parses cards from JSONArray and returns it as an array of cards
    private ArrayList<Card> parseJsonCards(JSONArray jsonArray) {
        ArrayList<Card> hand = new ArrayList<Card>();
        for (Object json: jsonArray) {
            JSONObject nextCard = (JSONObject) json;
            String suit = nextCard.getString("suit");
            String faceValue = nextCard.getString("face value");
            hand.add(new Card(suit, faceValue));
        }
        return hand;
    }

    // MODIFIES: data
    // EFFECTS: adds all read player data to data
    private void updatePlayerData(PlayerData data, JSONObject jsonObject) {
        data.setName(jsonObject.getString("name"));
        data.setHitCount(jsonObject.getInt("hitCount"));
        data.setStandCount(jsonObject.getInt("standCount"));
        data.setTotalDeposited(jsonObject.getInt("totalDeposited"));
        data.setTotalWithdrawn(jsonObject.getInt("totalWithdrawn"));
        data.setBankrollValue(jsonObject.getInt("bankroll"));
        ArrayList<Chip> chips = parseJsonChips(jsonObject.getJSONArray("bankroll chips"));
        data.setBankroll(chips);
    }

    // EFFECTS: parses chips from JSONArray and returns it as an array of chips
    private ArrayList<Chip> parseJsonChips(JSONArray jsonArray) {
        ArrayList<Chip> chips = new ArrayList<Chip>();
        for (Object json : jsonArray) {
            JSONObject nextChip = (JSONObject) json;
            int value = nextChip.getInt("chip");
            chips.add(new Chip(value));
        }
        return chips;
    }
}
