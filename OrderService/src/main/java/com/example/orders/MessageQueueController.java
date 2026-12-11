package com.example.orders;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageQueueController {

    private final AwsMessageQueueService messageQueueService;

    public MessageQueueController(AwsMessageQueueService messageQueueService) {
        this.messageQueueService = messageQueueService;
    }

    @PostMapping
    public ResponseEntity<PublishedMessage> publish(@RequestBody JsonNode data) {
        if (data == null || data.isNull()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A JSON message body is required");
        }
        String messageId = messageQueueService.publish(data);
        return ResponseEntity.accepted().body(new PublishedMessage(messageId));
    }

    @PostMapping("/consume")
    public List<AwsMessageQueueService.QueuedMessage> consume(
            @RequestParam(defaultValue = "1") int maxMessages,
            @RequestParam(defaultValue = "10") int waitTimeSeconds) {
        if (maxMessages < 1 || maxMessages > 10) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "maxMessages must be between 1 and 10");
        }
        if (waitTimeSeconds < 0 || waitTimeSeconds > 20) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "waitTimeSeconds must be between 0 and 20");
        }
        return messageQueueService.receive(maxMessages, waitTimeSeconds);
    }

    public record PublishedMessage(String messageId) {
    }
}
