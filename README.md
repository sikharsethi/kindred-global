# Kindred Global

A full-stack global social matching and real-time messaging web application built with **Java 21**, **Spring Boot**, **STOMP WebSockets**, and **PostgreSQL**. Every user profile, match, and chat message is backed live by PostgreSQL—no mock cards, fake counters, or simulated replies.

## Live Links
- **Frontend (Render Static Site):** [https://kindred-global-1.onrender.com](https://kindred-global-1.onrender.com)
- **Backend API (Render Docker Web Service):** [https://kindred-global.onrender.com/api/users](https://kindred-global.onrender.com/api/users)

## Key Features
- **Live PostgreSQL User Discovery:** Header counter and Discover deck pull registered users directly from `GET /api/users`.
- **Mutual-Match Logic:** Swipes are persisted in PostgreSQL; matches are created only when both users `LIKE` each other.
- **Real-Time Messaging (STOMP WebSockets):** Instant bi-directional chat with WebSocket broadcasts acting as the single source of truth to eliminate duplicate messages.
- **Golden Hour Time-Zone Sync:** Highlights overlapping awake windows between matched users across different time zones.
- **Cloud-Ready Deployment:** Multi-stage Dockerized Spring Boot backend connected to serverless PostgreSQL (**Neon.tech**), with environment-variable configuration for seamless local and cloud runs.

## Tech Stack
- **Backend:** Java 21, Spring Boot, Spring Data JPA (Hibernate), STOMP WebSockets, Maven
- **Database:** PostgreSQL (Docker locally, Neon.tech serverless in production)
- **Frontend:** HTML5, JavaScript, Tailwind CSS
- **DevOps & Hosting:** Docker (multi-stage build), Render (Web Service + Static Site), cron-job.org

## Project Structure
```text
kindred-global/
├── backend/
│   ├── Dockerfile              # Multi-stage Java 21 build & runtime image
│   ├── docker-compose.yml      # Local PostgreSQL container
│   ├── pom.xml
│   └── src/main/resources/
│       └── application.yml     # Env-var config with local defaults
└── frontend/
    └── index.html              # Single-file Tailwind + JS client
```

## Running Locally

### 1. Start PostgreSQL via Docker
```bash
cd backend
docker compose up -d
```

### 2. Run the Spring Boot Backend
`application.yml` defaults to the local Docker PostgreSQL database when no environment variables are set:
```bash
./mvnw spring-boot:run
```
The API will be available at `http://localhost:8080/api`.

### 3. Open the Frontend
Update `API_BASE` and `WS_URL` in `frontend/index.html` to point to `http://localhost:8080`, then open `frontend/index.html` in your browser (or via IntelliJ / Live Server).

## Production Environment Variables (Render)
| Variable | Description |
| :--- | :--- |
| `SPRING_DATASOURCE_URL` | JDBC URL (`jdbc:postgresql://<host>/neondb?sslmode=require`) |
| `SPRING_DATASOURCE_USERNAME` | Neon PostgreSQL role/username |
| `SPRING_DATASOURCE_PASSWORD` | Neon PostgreSQL password |
| `PORT` | Injected automatically by Render (defaults to `8080`) |

## Author
**Sikhar Sethi** — [GitHub](https://github.com/sikharsethi)
