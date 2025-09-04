package org.example.event;

import java.time.Instant;

public class ShippingScheduledEvent extends Event{
    public String orderId;
    public String shippingDate;

    public ShippingScheduledEvent(String eventId, Instant timestamp, String orderId, String shippingDate) {
        super(eventId, timestamp, EventType.ShippingScheduled);
        this.orderId = orderId;
        this.shippingDate = shippingDate;
    }

}
