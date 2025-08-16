# Spring Boot API Versioning Demo (Profile-Based Services)

This project demonstrates **four API versioning approaches** in Spring Boot while keeping **business logic separated by version** using **Spring Profiles** (`v1`, `v2`).

- Path versioning: `/api/v1/person`, `/api/v2/person`
- Request parameter versioning: `/api/person?version=1|2`
- Header versioning: `X-API-VERSION: 1|2` on `/api/person/header`
- Content negotiation (produces): `Accept: application/vnd.company.app-v1+json` or `...v2+json` on `/api/person/produces`

> 📝 With this profile-based setup, the **active Spring profile decides which DTO and service logic is used**. The controllers expose all versioned routes, but **responses come from the active version's service** (`PersonServiceV1` or `PersonServiceV2`).

## Requirements
- JDK 17+
- Maven 3.8+

## API Documentation
This project includes Swagger/OpenAPI documentation. After starting the application, you can access:
- Swagger UI: http://localhost:9019/swagger-ui.html
- OpenAPI JSON: http://localhost:9019/api-docs

## Run

### Run with V1 (default)
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=v1
```
or set in `src/main/resources/application.properties`:
```properties
spring.profiles.active=v1
```

### Run with V2
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=v2
```

## Try it

### Path versioning
```bash
curl -s http://localhost:9019/api/v1/person | jq .
curl -s http://localhost:9019/api/v2/person | jq .
```

### Param versioning
```bash
curl -s "http://localhost:9019/api/person?version=1" | jq .
curl -s "http://localhost:9019/api/person?version=2" | jq .
```

### Header versioning
```bash
curl -s -H "X-API-VERSION: 1" http://localhost:9019/api/person/header | jq .
curl -s -H "X-API-VERSION: 2" http://localhost:9019/api/person/header | jq .
```

### Produces (Accept header) versioning
```bash
curl -s -H "Accept: application/vnd.company.app-v1+json" http://localhost:9019/api/person/produces | jq .
curl -s -H "Accept: application/vnd.company.app-v2+json" http://localhost:9019/api/person/produces | jq .
```

## Notes

- When **profile `v1`** is active, all endpoints return **`PersonV1`** shape: `{ "name": "..." }`.
- When **profile `v2`** is active, all endpoints return **`PersonV2`** shape: `{ "firstName": "...", "lastName": "..." }`.
- This is ideal if each version has **different business logic or data model** and you want **clean separation** via profiles.
- For a real multi-version API serving both versions **at the same time**, you'd register **both service beans** and wire them explicitly per controller/method (hybrid approach). This demo intentionally uses **profiles only** as requested.

## Build
```bash
mvn clean package
java -jar target/versioning-demo-0.0.1-SNAPSHOT.jar --spring.profiles.active=v2
```
