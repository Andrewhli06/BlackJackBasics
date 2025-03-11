package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

public class GameData implements Writable {

    public GameData() {
        // stub: something to do with shoe cards, dealer hand, player hand, as well as dealer object information
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // add stuff to json object
        return json;
    }

}
