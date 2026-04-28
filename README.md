# Realtime Support Chat

Runnable support-chat prototype with conversations and message history.

## Run

```bash
mvn spring-boot:run
```

Open `http://localhost:8080`.

## Tech Stack

- Java 21
- Spring Boot 3.5.x
- Spring Web and Bean Validation
- Browser UI for conversation testing

## What I Am Learning

- Customer-support workflow modeling.
- Message and conversation APIs.
- How to evolve polling into WebSocket messaging.

## APIs

- `GET /api/conversations`
- `POST /api/conversations`
- `GET /api/messages`
- `POST /api/messages`
