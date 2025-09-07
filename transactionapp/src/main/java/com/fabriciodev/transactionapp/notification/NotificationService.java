package com.fabriciodev.transactionapp.notification;

import org.springframework.stereotype.Service;

import com.fabriciodev.transactionapp.transaction.Transaction;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationProducer notificationProducer;
    
    public void notify(Transaction transaction) {
        notificationProducer.sendNotification(transaction);
    }

}
