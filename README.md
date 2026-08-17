# AI-Assisted URL Shortener

Production-oriented URL shortener prototype demonstrating engineer-led AI-assisted software engineering.

## Stack
Java 17, Spring Boot, PostgreSQL, JPA, JUnit 5, Testcontainers, Docker, Actuator, OpenAPI.

## Run locally

1. Start PostgreSQL:
   docker compose up -d
2. Run:
   mvn spring-boot:run
3. Open Swagger:
   http://localhost:8080/swagger-ui.html

## Create a URL

curl -X POST http://localhost:8080/api/v1/urls   -H "Content-Type: application/json"   -d '{"longUrl":"https://example.com/products/123","expiresAt":"2027-12-31T23:59:59Z"}'

Then open the returned shortUrl or:
curl -i http://localhost:8080/<shortCode>

## Analytics
GET /api/v1/urls/{shortCode}/analytics

## Disable
DELETE /api/v1/urls/{shortCode}

## Health
GET /actuator/health

## Design decisions
- Modular monolith for low operational complexity.
- PostgreSQL uniqueness constraint protects short-code allocation under concurrency.
- Secure random Base62 codes avoid exposing database identifiers.
- Redirects are not dependent on analytics success.
- Server-side destination fetching is intentionally not performed, reducing SSRF risk.
- Raw client IPs are not persisted.

## AI-assisted engineering
AI should be used task-by-task with explicit intent, constraints, acceptance criteria, and technical context. Every generated output is reviewed, tested, and classified as GENERATED, EDITED, REJECTED, or HUMAN. See docs/ai-engineering-log.md.

## Production evolution
For larger scale, consider Redis caching, asynchronous analytics, rate limiting, authentication, centralized observability, and horizontal scaling based on measured workload.
