# Order Service

Spring Boot REST service for creating, listing, updating, and deleting orders.

Run with `mvn spring-boot:run`; the service listens on port 8087 by default.
The API is available directly at `/orders` and `/orders/{id}`. The API Gateway
exposes it under `/api/orders`.

Order JSON fields are `productName`, `quantity`, and `unitPrice`. The database
uses an in-memory H2 instance by default; set `DATABASE_URL` to use another
JDBC database and `SERVER_PORT` to change the listening port.
