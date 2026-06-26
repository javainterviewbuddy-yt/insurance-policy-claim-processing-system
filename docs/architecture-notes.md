# Architecture Notes

This prototype uses the following design:

- React frontend / internal claims dashboard calls backend APIs.
- NGINX Ingress style routing is documented in `nginx-gateway/nginx.conf`.
- Java Spring Boot microservices handle business logic.
- PostgreSQL stores structured policy and claim data.
- MongoDB stores flexible claim document metadata.
- Hazelcast caches premium rules and frequently used configuration.
- RabbitMQ handles asynchronous notification and audit events.
- Keycloak is included as the identity provider concept.
