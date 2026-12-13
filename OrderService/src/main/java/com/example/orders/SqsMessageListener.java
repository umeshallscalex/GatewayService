package com.example.orders;


import io.awspring.cloud.sqs.annotation.SqsListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "aws.sqs.listener.enabled", havingValue = "true")
public class SqsMessageListener {

    private static final Logger logger = LoggerFactory.getLogger(SqsMessageListener.class);

    private final AwsMessageQueueService messageQueueService;

    public SqsMessageListener(AwsMessageQueueService messageQueueService) {
        this.messageQueueService = messageQueueService;
    }

    @SqsListener(queueNames = "${aws.sqs.queue-name}")
    public void consume(String messageBody) {
        messageQueueService.parsePayload(messageBody);
        System.out.println("Received SQS message: " + messageBody);
        logger.info("Successfully consumed and parsed an SQS message");
    }
}
