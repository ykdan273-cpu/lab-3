package ru.rksp.lab3.dataservice.entity;

import java.time.OffsetDateTime;

public class UserEvent {
    private String eventType;
    private OffsetDateTime eventTime;

    public UserEvent() {}

    public UserEvent(String eventType, OffsetDateTime eventTime) {
        this.eventType = eventType;
        this.eventTime = eventTime;
    }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public OffsetDateTime getEventTime() { return eventTime; }
    public void setEventTime(OffsetDateTime eventTime) { this.eventTime = eventTime; }
}

