package com.fabriciodev.transactionapp.notification;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fabriciodev.transactionapp.transaction.Transaction;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationProducer {
    
    private final KafkaTemplate<String, Transaction> kafkaTemplate;
    
    public void sendNotification(Transaction transaction) {
        kafkaTemplate.send("transaction-notification", transaction);
    }
}
