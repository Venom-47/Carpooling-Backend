# Carpooling System Backend (Guided Spring Boot Build)

A step-by-step backend learning project evolving the **Carpooling System – Phase 1** specification from an in-memory Spring Boot REST API into a production-style PostgreSQL-backed service.

## Milestones
1. **Milestone 1 (In-Memory Foundations)**: Part 1 (Users) & Part 2 (Vehicles) REST APIs, DTO validation, global exception handling, unit tests.
2. **Milestone 2 (Core Engine)**: Part 3 (Request Ride & matching/waitlist), Part 4 (Complete Ride + monotonic forward advance + cascading waitlist), Part 5 (Cancel Ride), Part 6 (System Summary endpoint).
3. **Milestone 3 (Persistence & Concurrency)**: Replace `InMemory*Repo` with PostgreSQL + Docker Compose + Spring Data JPA + transactions & locking.
4. **Milestone 4 (Production Polish)**: Pagination, Spring Security + JWT (optional), OpenAPI refinement, MockMvc slice tests.

## Running & Testing (Java 21)
```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
/home/venom/.m2/wrapper/dists/apache-maven-3.9.16/56ba1f9f/bin/mvn -o test
/home/venom/.m2/wrapper/dists/apache-maven-3.9.16/56ba1f9f/bin/mvn -o spring-boot:run
```

Swagger UI (once running): `http://localhost:8080/swagger-ui.html`
