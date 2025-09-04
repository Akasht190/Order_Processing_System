package org.example.util;
import org.example.event.*;
import org.example.model.Item;
import org.json.*;


import java.io.BufferedReader;
import java.util.*;
import java.io.FileReader;
import java.time.Instant;




public class EventParser {
    public static List<Event> parseEventsFromFile(String filePath) {
        List<Event> events = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                JSONObject json = new JSONObject(line);
                String eventTypeStr = json.getString("eventType");
                EventType type = EventType.valueOf(eventTypeStr);
                String eventId = json.getString("eventId");
                Instant timestamp = Instant.parse(json.getString("timestamp"));

                switch (type) {
                    case OrderCreated -> {
                        String orderId = json.getString("orderId");
                        String customerId = json.getString("customerId");
                        double totalAmount = json.getDouble("totalAmount");
                        JSONArray itemsArray = json.getJSONArray("items");
                        List<Item> items = new ArrayList<>();
                        for (int i = 0; i < itemsArray.length(); i++) {
                            JSONObject itemJson = itemsArray.getJSONObject(i);
                            items.add(new Item(itemJson.getString("itemId"), itemJson.getInt("qty")));
                        }
                        events.add(new OrderCreatedEvent(eventId, timestamp, orderId, customerId, items, totalAmount));
                    }
                    case PaymentReceived -> {
                        String orderId = json.getString("orderId");
                        double amountPaid = json.getDouble("amountPaid");
                        events.add(new PaymentReceivedEvent(eventId, timestamp, orderId, amountPaid));
                    }

                    case ShippingScheduled -> {
                        String orderId = json.getString("orderId");
                        String shippingDate = json.getString("shippingDate");
                        events.add(new ShippingScheduledEvent(eventId, timestamp, orderId, shippingDate));
                    }
                    case OrderCancelled -> {
                        String orderId = json.getString("orderId");
                        String reason = json.getString("reason");
                        events.add(new OrderCancelledEvent(eventId, timestamp, orderId, reason));
                    }
                    default -> System.out.println("Unknown event type: " + eventTypeStr);
                }
            }

        } catch (Exception e) {
            //System.err.println("Error parsing events: " + e.getMessage());
            e.printStackTrace();
        }

        return events;

    }
}
