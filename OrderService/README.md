# Order Service

Spring Boot REST service for creating, listing, updating, and deleting orders.

Run with `mvn spring-boot:run`; the service listens on port 8087 by default.
The API is available directly at `/orders` and `/orders/{id}`. The API Gateway
exposes it under `/api/orders`.

Build and run the Docker image from this directory with
`docker build -t order-service .` and
`docker run --rm -p 8087:8087 --env-file .env order-service`. Keep AWS
credentials in the ignored `.env` file or use an AWS role/profile; never bake
them into the image.

Order JSON fields are `productName`, `quantity`, and `unitPrice`. The database
uses an in-memory H2 instance by default; set `DATABASE_URL` to use another
JDBC database and `SERVER_PORT` to change the listening port.

Order persistence is provided by two `OrderService` beans with the same JPA
CRUD behavior. `PrimaryOrderService` is marked `@Primary` and is injected into
the controller by type. `QualifiedOrderService` is named
`qualifiedOrderService` and can be selected explicitly with
`@Qualifier("qualifiedOrderService")`.

## SNS and SQS messaging

The messaging API publishes JSON messages to an SNS topic; an SNS subscription
delivers them to an SQS queue, which the consume API reads and deletes after
successfully parsing. Create the topic and queue in the same AWS region,
subscribe the queue to the topic, and allow that topic to send messages to the
queue. SNS raw message delivery may be enabled or disabled.

Configure `AWS_REGION` (defaults to `us-east-1`), `AWS_SNS_TOPIC_ARN`, and
`AWS_SQS_QUEUE_URL`. AWS credentials are resolved using the AWS SDK's default
credential provider chain (for example, an AWS profile, environment credentials,
or an IAM role). Without the topic or queue setting, the corresponding endpoint
returns `503 Service Unavailable`.

Publish a JSON message with `POST /messages`:

```json
{"event":"order.created","orderId":123}
```

The service returns `202 Accepted` with the SNS message ID. Consume up to ten
messages with `POST /messages/consume?maxMessages=5&waitTimeSeconds=10`; the
response contains message IDs and JSON data, and an empty queue returns `[]`.
The wait time can be from 0 to 20 seconds. Both paths are also available through
the API Gateway at the same paths.
