package com.example.orders;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;

import java.util.List;

@Service
public class AwsMessageQueueService {

    private final SnsClient snsClient;
    private final SqsClient sqsClient;
    private final ObjectMapper objectMapper;
    private final String topicArn;
    private final String queueUrl;

    public AwsMessageQueueService(
            SnsClient snsClient,
            SqsClient sqsClient,
            ObjectMapper objectMapper,
            @Value("${aws.sns.topic-arn:}") String topicArn,
            @Value("${aws.sqs.queue-url:}") String queueUrl) {
        this.snsClient = snsClient;
        this.sqsClient = sqsClient;
        this.objectMapper = objectMapper;
        this.topicArn = topicArn;
        this.queueUrl = queueUrl;
    }

    public String publish(JsonNode data) {
        if (topicArn.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE, "AWS_SNS_TOPIC_ARN is not configured");
        }
        return snsClient.publish(PublishRequest.builder()
                        .topicArn(topicArn)
                        .message(data.toString())
                        .build())
                .messageId();
    }

    public List<QueuedMessage> receive(int maxMessages, int waitTimeSeconds) {
        if (queueUrl.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE, "AWS_SQS_QUEUE_URL is not configured");
        }

        List<Message> messages = sqsClient.receiveMessage(ReceiveMessageRequest.builder()
                        .queueUrl(queueUrl)
                        .maxNumberOfMessages(maxMessages)
                        .waitTimeSeconds(waitTimeSeconds)
                        .build())
                .messages();

        List<ReceivedMessage> queuedMessages = messages.stream()
                .map(message -> new ReceivedMessage(
                        message.messageId(), message.receiptHandle(), parsePayload(message.body())))
                .toList();

        for (ReceivedMessage queuedMessage : queuedMessages) {
            sqsClient.deleteMessage(DeleteMessageRequest.builder()
                    .queueUrl(queueUrl)
                    .receiptHandle(queuedMessage.receiptHandle())
                    .build());
        }

        return queuedMessages.stream()
                .map(message -> new QueuedMessage(message.messageId(), message.data()))
                .toList();
    }

    private JsonNode parsePayload(String body) {
        try {
            JsonNode parsedBody = objectMapper.readTree(body);
            if (parsedBody != null
                    && "Notification".equals(parsedBody.path("Type").asText())
                    && parsedBody.path("Message").isTextual()) {
                JsonNode payload = objectMapper.readTree(parsedBody.path("Message").asText());
                if (payload == null) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_GATEWAY, "Received an empty SNS message from SQS");
                }
                return payload;
            }
            if (parsedBody == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY, "Received an empty message body from SQS");
            }
            return parsedBody;
        } catch (JacksonException exception) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY, "Received a non-JSON message from SQS", exception);
        }
    }

    private record ReceivedMessage(String messageId, String receiptHandle, JsonNode data) {
    }

    public record QueuedMessage(String messageId, JsonNode data) {
    }
}
