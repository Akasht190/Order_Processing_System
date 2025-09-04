package org.example;


import org.example.event.Event;
import org.example.observer.AlertObserver;
import org.example.observer.LoggerObserver;
import org.example.processor.EventProcessor;
import org.example.util.EventParser;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws IOException {
        String eventFile = "events.json";

        List<Event> events = EventParser.parseEventsFromFile(eventFile);
        EventProcessor processor = new EventProcessor();

        // Register observers
        processor.registerObserver(new LoggerObserver());
        processor.registerObserver(new AlertObserver());

        for (Event event : events) {
            processor.process(event);
        }
    }
}