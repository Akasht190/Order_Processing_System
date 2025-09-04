package org.example.event;

import  java.time.Instant;

public  abstract class Event {
    protected String eventId;
    protected Instant timestamp;
    protected EventType eventType;

    public Event(String eventId, Instant timestamp, EventType eventType) {
        this.eventId = eventId;
        this.timestamp = timestamp;
        this.eventType = eventType;
    }

    public EventType getEventType() {
        return eventType;
    }

    public String getEventId() {
        return eventId;
    }

}
