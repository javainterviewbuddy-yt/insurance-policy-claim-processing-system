# Insurance Policy & Claim Processing System

Enterprise-style Java Spring Boot microservices prototype for insurance policy creation, premium calculation, claim registration, document verification, claim approval, settlement event processing, notifications, audit logging, RabbitMQ messaging, Hazelcast caching, PostgreSQL, MongoDB, and Keycloak concept.

## Project Purpose

This project is created for learning and interview preparation. It demonstrates how an insurance company can manage:

- Customer registration
- Policy creation
- Premium calculation
- Claim registration
- Claim eligibility validation
- Claim document upload metadata
- Claim approval/rejection
- Claim status history
- RabbitMQ event publishing
- Notification event consumption
- Audit event storage

## Tech Stack

This project intentionally uses a different supporting stack than the Payment Gateway project.

- Java 17
- Spring Boot 3.3.6
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Spring Data MongoDB
- RabbitMQ
- Hazelcast distributed cache
- Spring Cloud OpenFeign
- Keycloak concept with OAuth2/OpenID Connect
- Maven
- Docker Compose
- NGINX Ingress style routing config

## Services

| Service | Port | Responsibility |
|---|---:|---|
| customer-service | 8091 | Customer registration and lookup |
| policy-service | 8092 | Policy creation, policy lookup, status update |
| premium-service | 8093 | Premium calculation and Hazelcast rule caching |
| claim-service | 8094 | Claim registration, validation, approval, rejection, RabbitMQ producer |
| document-service | 8095 | Claim document metadata storage using MongoDB |
| notification-service | 8096 | RabbitMQ consumer for notification events |
| audit-service | 8097 | RabbitMQ consumer and audit log storage |

## Architecture

See: `docs/insurance_policy_system_architecture.png`

## Run Infrastructure

```bash
docker compose up -d
```

This starts:

- PostgreSQL
- MongoDB
- RabbitMQ Management UI
- Keycloak

RabbitMQ UI:

```text
http://localhost:15672
username: guest
password: guest
```

Keycloak UI:

```text
http://localhost:8088
username: admin
password: admin
```

## Run Services

Open the project in IntelliJ and run services one by one:

```bash
mvn clean install
cd customer-service && mvn spring-boot:run
cd policy-service && mvn spring-boot:run
cd premium-service && mvn spring-boot:run
cd notification-service && mvn spring-boot:run
cd audit-service && mvn spring-boot:run
cd claim-service && mvn spring-boot:run
cd document-service && mvn spring-boot:run
```

## Important Flow

1. Create customer using Customer Service.
2. Create policy using Policy Service.
3. Policy Service calls Premium Service using OpenFeign.
4. Premium Service calculates premium and uses Hazelcast cache for premium rules.
5. Register claim using Claim Service.
6. Claim Service calls Policy Service to validate policy status and coverage.
7. Claim Service saves claim and claim history in PostgreSQL.
8. Claim Service publishes claim registered event to RabbitMQ.
9. Notification Service consumes events and simulates email/SMS notification.
10. Audit Service consumes audit events and saves audit logs.
11. Document Service stores claim document metadata in MongoDB.

## Sample Claim Registration Request

```http
POST http://localhost:8094/claims
Content-Type: application/json
```

```json
{
  "policyId": 1,
  "customerId": 1,
  "claimType": "HEALTH",
  "claimAmount": 75000,
  "incidentDate": "2026-06-20",
  "claimReason": "Hospitalization claim"
}
```

## Interview Points Covered

- Microservices architecture
- PostgreSQL + MongoDB usage
- RabbitMQ event-driven communication
- Hazelcast caching
- Feign client service-to-service communication
- Claim status lifecycle
- Policy validation before claim registration
- Audit logging
- Notification event processing
- Exception handling
- Keycloak/OAuth2 concept
- NGINX Ingress style routing

## Disclaimer

This project is created only for educational and interview preparation purposes. The client name SecureLife Insurance Group, UK is fictional. All business flows and examples are created for learning.
