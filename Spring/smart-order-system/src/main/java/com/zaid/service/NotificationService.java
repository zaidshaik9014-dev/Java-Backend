package com.zaid.service;

import org.springframework.stereotype.Component;

@Component
public class NotificationService {

    public void sendNotification(String productName) {
        System.out.println("Order confirmation sent for: " + productName);
    }

}