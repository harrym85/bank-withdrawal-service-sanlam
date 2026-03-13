package com.example.bank;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class OutboxRepository {

    private final JdbcTemplate jdbcTemplate;

    public OutboxRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(String eventType, String payload) {
        String sql = """
                INSERT INTO outbox_events (event_type, payload, status, created_at)
                VALUES (?, ?, ?, ?)
                """;

        return jdbcTemplate.update(
                sql,
                eventType,
                payload,
                "PENDING",
                Timestamp.valueOf(LocalDateTime.now())
        );
    }

    public List<OutboxEvent> findPending() {
        String sql = """
                SELECT event_id, event_type, payload, status, created_at
                FROM outbox_events
                WHERE status = 'PENDING'
                ORDER BY event_id
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new OutboxEvent(
                        rs.getLong("event_id"),
                        rs.getString("event_type"),
                        rs.getString("payload"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                )
        );
    }

    public int markAsSent(Long eventId) {
        String sql = "UPDATE outbox_events SET status = 'SENT' WHERE event_id = ?";
        return jdbcTemplate.update(sql, eventId);
    }
}