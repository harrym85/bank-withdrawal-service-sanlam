package com.example.bank;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class OutboxProcessor {

    private static final Logger log = LoggerFactory.getLogger(OutboxProcessor.class);

    private final OutboxRepository outboxRepository;
    private final WithdrawalEventPublisher eventPublisher;
    private final ObjectMapper objectMapper;

    public OutboxProcessor(OutboxRepository outboxRepository,
                           WithdrawalEventPublisher eventPublisher,
                           ObjectMapper objectMapper) {
        this.outboxRepository = outboxRepository;
        this.eventPublisher = eventPublisher;
        this.objectMapper = objectMapper;
    }

    @Scheduled(fixedDelay = 5000)
    public void processPendingEvents() {
        List<OutboxEvent> events = outboxRepository.findPending();

        for (OutboxEvent outboxEvent : events) {
            try {
                WithdrawalEvent event =
                        objectMapper.readValue(outboxEvent.getPayload(), WithdrawalEvent.class);

                eventPublisher.publish(event);

                outboxRepository.markAsSent(outboxEvent.getEventId());

                log.info("Successfully published outbox event id={} type={}",
                        outboxEvent.getEventId(),
                        outboxEvent.getEventType());

            } catch (Exception e) {
                log.error("Failed to process outbox event id={}",
                        outboxEvent.getEventId(), e);
            }
        }
    }
}