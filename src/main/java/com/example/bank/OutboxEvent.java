package com.example.bank;

import java.time.LocalDateTime;

public class OutboxEvent {

    private final Long eventId;
    private final String eventType;
    private final String payload;
    private final String status;
    private final LocalDateTime createdAt;

    public OutboxEvent(Long eventId, String eventType, String payload, String status, LocalDateTime createdAt) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.payload = payload;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getEventId() {
        return eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getPayload() {
        return payload;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}