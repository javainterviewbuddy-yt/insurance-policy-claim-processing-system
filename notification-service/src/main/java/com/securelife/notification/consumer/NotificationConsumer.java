package com.securelife.notification.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class NotificationConsumer {

    @RabbitListener(queues = "claim.registered.queue")
    public void handleClaimRegistered(Map<String, Object> event) {
        System.out.println("Sending claim registration notification: " + event);
    }

    @RabbitListener(queues = "claim.approved.queue")
    public void handleClaimApproved(Map<String, Object> event) {
        System.out.println("Sending claim approval notification: " + event);
    }

    @RabbitListener(queues = "claim.rejected.queue")
    public void handleClaimRejected(Map<String, Object> event) {
        System.out.println("Sending claim rejection notification: " + event);
    }

    @RabbitListener(queues = "claim.document.uploaded.queue")
    public void handleDocumentUploaded(Map<String, Object> event) {
        System.out.println("Sending document uploaded notification: " + event);
    }
}
