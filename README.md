# Real-Time Notification Service

Initial Spring Boot boilerplate for a **Real-Time Notification Service** built with Java 21, Spring Boot, PostgreSQL, and Testcontainers.

---

## Project Overview

This repository provides the foundational backend setup for a scalable notification service. It currently includes:

- Spring Boot 4.2.1 project setup using Maven Wrapper (`mvnw` / `mvnw.cmd`)
- Environment-based PostgreSQL and JPA/Hibernate configuration
- A baseline Spring Security filter chain (JWT authentication will be added later)
- A health-check endpoint (`GET /api/health`)
- Testcontainers PostgreSQL integration test scaffolding

> **Note:** Notification domain models, business logic, RabbitMQ/Redis/WebSocket integrations, and JWT authentication are intentionally deferred to later development phases.

---

## Technology Stack

- **Language:** Java 21
- **Framework:** Spring Boot 4.2.1 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-security`, `spring-boot-starter-validation`, `spring-boot-devtools`)
- **Database:** PostgreSQL
- **Build Tool:** Maven (via Maven Wrapper `mvnw` / `mvnw.cmd`)
- **Developer Productivity:** Lombok
- **Testing:** Spring Boot Test (`spring-boot-starter-*-test`), JUnit 5, Testcontainers (`testcontainers-postgresql`, `testcontainers-junit-jupiter`)

---

## Prerequisites

1. **Java Development Kit (JDK) 21**
   - Verify with `java -version` and `javac -version` (both should report `21.x`).
   - Ensure `JAVA_HOME` points to your JDK 21 installation directory and `%JAVA_HOME%\bin` is on your `PATH`.
2. **Docker Desktop** (must be running for Testcontainers and optional local PostgreSQL containers)
   - Verify with `docker info`.
3. **PostgreSQL**
   - Either a local PostgreSQL instance or a PostgreSQL Docker container matching the settings in `.env`.

> A separate global Maven installation is **not** required because the Maven Wrapper (`mvnw` / `mvnw.cmd`) is included.

---

## Installation Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd notify-me
   ```

2. **Configure environment variables**
   Copy `.env.example` to `.env` and update the placeholder values (especially `DB_PASSWORD`):
   ```powershell
   Copy-Item .env.example .env
   ```
   On macOS/Linux:
   ```bash
   cp .env.example .env
   ```

3. **Create the PostgreSQL database**
   Ensure a PostgreSQL server is running and create the database defined by `DB_NAME` (default: `notification_db`).
   For example, using Docker:
   ```bash
   docker run -d --name notify-postgres \
     -e POSTGRES_DB=notification_db \
     -e POSTGRES_USER=postgres \
     -e POSTGRES_PASSWORD=your_postgres_password_here \
     -p 5432:5432 \
     postgres:17
   ```

---

## How to Run the Application

### Run with Maven Wrapper

On **Windows (PowerShell / CMD)**:
```powershell
.\mvnw.cmd spring-boot:run
```

On **macOS / Linux**:
```bash
./mvnw spring-boot:run
```

### Verify the Health Endpoint

Once the application starts, send a `GET` request to:
```text
http://localhost:8080/api/health
```

Expected response (`200 OK`):
```json
{
  "status": "UP",
  "service": "notification-service",
  "timestamp": "2026-12-24T00:00:00.000000Z"
}
```

### Run Tests (Requires Docker Running)

```powershell
.\mvnw.cmd test
```

---

## Project Structure

```text
notify-me/
├── .mvn/wrapper/                  # Maven Wrapper configuration
├── .env.example                   # Environment variable template
├── .gitignore                     # Git ignore rules (Java, Maven, IntelliJ, Antigravity, .env)
├── mvnw                           # Maven Wrapper script (Unix)
├── mvnw.cmd                       # Maven Wrapper script (Windows)
├── pom.xml                        # Maven project configuration and dependencies
├── README.md                      # Project documentation
└── src/
    ├── main/
    │   ├── java/com/sahil/notificationservice/
    │   │   ├── config/            # Application configuration classes
    │   │   ├── consumer/          # Message consumers (future phase)
    │   │   ├── controller/        # REST controllers (HealthController)
    │   │   ├── dto/               # Request/response DTOs
    │   │   ├── entity/            # JPA entities
    │   │   ├── enums/             # Domain enums
    │   │   ├── exception/         # Custom exceptions & global handlers
    │   │   ├── producer/          # Message producers (future phase)
    │   │   ├── repository/        # Spring Data JPA repositories
    │   │   ├── security/          # Security configuration (SecurityConfig)
    │   │   ├── service/           # Business logic services
    │   │   └── NotificationServiceApplication.java
    │   └── resources/
    │       └── application.yml    # Spring Boot & JPA configuration
    └── test/
        └── java/com/sahil/notificationservice/
            ├── NotificationServiceApplicationTests.java
            ├── TestNotificationServiceApplication.java
            └── TestcontainersConfiguration.java
```
