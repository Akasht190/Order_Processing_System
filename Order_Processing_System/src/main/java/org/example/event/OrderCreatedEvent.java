package org.example.event;

import org.example.model.Item;

import  java.time.Instant;
import  java.util.*;

public class OrderCreatedEvent  extends  Event{
    public String orderId;
    public String customerId;
    public List<Item> items;
    public double totalAmount;

    public OrderCreatedEvent(String eventId, Instant timestamp, String orderId, String customerId, List<Item> items, double totalAmount) {
        super(eventId, timestamp, EventType.OrderCreated);
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
    }

}
