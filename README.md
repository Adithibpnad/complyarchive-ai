# ComplyArchive AI

ComplyArchive AI is a portfolio-ready full-stack project inspired by enterprise communication compliance platforms. It simulates archiving, risk scoring, search, and review workflows for regulated business communications.

## Why this project is strong for interviews
- Uses Java 17 + Spring Boot for REST API design.
- Stores archived communications in MongoDB.
- Includes AI-assisted risk scoring with explainable rule-based logic.
- Shows microservices-style separation with scoring, search, and review services.
- Includes a clean frontend dashboard with enterprise-style workflows.
- Adds Swagger, Docker, seed data, and JUnit tests.

## Folder structure
```text
complyarchive-ai/
├── backend/
│   ├── src/main/java/com/complyarchive/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── model/
│   │   ├── repository/
│   │   └── service/
│   ├── src/main/resources/
│   ├── src/test/java/com/complyarchive/service/
│   ├── Dockerfile
│   └── pom.xml
├── frontend/
│   ├── src/app/models/
│   ├── src/app/services/
│   └── index.html
├── docker-compose.yml
└── README.md
```

## Features
- Dashboard with archived count, flagged count, safe count, risky channels, and recent suspicious messages.
- Multi-channel ingestion for Email, SMS, WhatsApp, Teams, Slack, and Voice Transcript.
- Rule-based risk scoring from 0 to 100 with clear reasons.
- Archive search with content, channel, sender, risk level, and date filters.
- Review queue to clear or escalate risky messages.
- Message detail page with metadata and review history.
- 24 realistic seeded records for a strong demo.

## Backend setup
### 1. Start MongoDB
Option A: local MongoDB
```bash
mongod --dbpath /path/to/your/db
```

Option B: Docker
```bash
docker compose up mongo -d
```

### 2. Run backend
```bash
cd backend
mvn spring-boot:run
```
Backend URL: [http://localhost:8080](http://localhost:8080)
Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Frontend setup
This project keeps the frontend intentionally simple so it is easy to finish and explain in under an hour.

```bash
cd frontend
python3 -m http.server 4200
```
Open: [http://localhost:4200](http://localhost:4200)

## Docker compose
```bash
docker compose up --build
```
This starts MongoDB and the Spring Boot backend. Serve the frontend separately with Python or any static server.

## API endpoints
- `POST /api/messages`
- `GET /api/messages`
- `GET /api/messages/{id}`
- `GET /api/messages/search`
- `GET /api/messages/flagged`
- `PUT /api/messages/{id}/review`
- `GET /api/dashboard/summary`

## Sample cURL requests
### Create a message
```bash
curl -X POST http://localhost:8080/api/messages   -H "Content-Type: application/json"   -d '{
    "channel":"WHATSAPP",
    "sender":"advisor@firm.com",
    "recipient":"client@firm.com",
    "timestamp":"2026-05-05T10:15:00Z",
    "content":"Please move this to personal WhatsApp and delete this after review.",
    "region":"US"
  }'
```

### Search messages
```bash
curl "http://localhost:8080/api/messages/search?query=delete%20this&riskLevel=HIGH_RISK"
```

### Review a message
```bash
curl -X PUT http://localhost:8080/api/messages/{id}/review   -H "Content-Type: application/json"   -d '{"reviewStatus":"ESCALATED","reviewerNotes":"Escalated due to off-channel language"}'
```

## Risk scoring logic
The `RiskScoringService` mimics AI-assisted compliance review with explainable rules.
- Suspicious phrases add weighted points.
- Certain channels like WhatsApp and Voice Transcript get extra scrutiny.
- Messages in regulated regions add a small score bump.
- The system labels messages as SAFE, REVIEW, or HIGH_RISK.

## Interview demo flow
1. Start the backend and frontend.
2. Log in through the mock analyst page.
3. Show seeded dashboard metrics.
4. Search for terms like `guaranteed return`, `off-channel`, or `personal WhatsApp`.
5. Open a risky message and explain the score reasons.
6. Clear one message and escalate another in the review queue.
7. Create a new message from the ingestion form and show the dashboard update.

## Talking points for resume or interview
- Built a Java Spring Boot backend for a compliance communication archive.
- Designed REST endpoints for ingestion, search, review, and dashboard analytics.
- Used MongoDB to store message records and metadata.
- Implemented explainable AI-style risk scoring using rule-based detection.
- Structured backend services around scoring, search, and review workflow separation.
- Added unit tests for risk scoring and startup seed data for demos.
- Created a professional frontend for analyst workflows using TypeScript-style models and API services.

## Easy one-hour scope
If you truly want to finish this quickly, build and demo in this order:
1. Run MongoDB.
2. Run Spring Boot backend.
3. Open the static frontend.
4. Demo dashboard, search, and review queue.
5. Skip Docker on first pass and add it later.
