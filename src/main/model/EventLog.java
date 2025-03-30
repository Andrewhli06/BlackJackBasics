package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

// Source: CPSC 210 AlarmSystem starter
//         Frameworks largely modified for this application
public class EventLog implements Iterable<Event> {

    private static EventLog theLog;
    private Collection<Event> events;

    // EFFECTS: represents a log of events in blackjack game (i.e. button presses,
    // etc)
    private EventLog() {
        events = new ArrayList<Event>();
    }

    // EFFECTS: gets instance of EventLog - creates it if it doesn't already exist
    public static EventLog getInstance() {
        if (theLog == null) {
            theLog = new EventLog();
        }

        return theLog;
    }

    // EFFECTS: adds event e to event log
    public void logEvent(Event e) {
        events.add(e);
    }

    // EFFECTS: clears the event log and logs the event
    public void clear() {
        events.clear();
        logEvent(new Event("Event log cleared."));
    }

    @Override
    public Iterator<Event> iterator() {
        return events.iterator();
    }
}
