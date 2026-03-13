# Bank Withdrawal Event-Driven Service

This project demonstrates an improved banking withdrawal system using:

- Spring Boot
- Kafka
- AWS SNS
- Transactional Outbox Pattern

## Architecture

The system follows an event-driven architecture.

Withdrawal events are published to:

- Kafka (internal systems)
- AWS SNS (external integrations)

## Run the project

See the documentation in `/docs`.