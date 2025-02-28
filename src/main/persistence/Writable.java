package persistence;

import org.json.JSONObject;

// Source: CPSC 210 JsonSerializationDemo
//         Frameworks largely modified for this application's use
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}

