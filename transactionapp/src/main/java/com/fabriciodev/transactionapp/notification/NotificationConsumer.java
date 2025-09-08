package com.fabriciodev.transactionapp.notification;

import java.util.Collections;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fabriciodev.transactionapp.transaction.Transaction;

@Service
public class NotificationConsumer {
    
    public RestClient restClient;

    public NotificationConsumer(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("http://notificationapp:8080/notify").build();
    }

    @KafkaListener(topics = "transaction-notification", groupId = "transactionapp-backend")
    public void receiveNotification(Transaction transaction) {

        var response = restClient.post().body(Collections.emptyMap()).retrieve().toEntity(Notification.class);

        if (response.getStatusCode().isError() || !response.getBody().message()) {
            throw new NotificationException("Error sending notification!");
        }
    }
}
