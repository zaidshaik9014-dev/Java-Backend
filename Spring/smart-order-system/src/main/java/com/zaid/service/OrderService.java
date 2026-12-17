package com.zaid.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.zaid.payment.PaymentService;

@Component
public class OrderService {

    private final PaymentService paymentService;
    private final NotificationService notificationService;

    public OrderService(
            @Qualifier("cardPayment") PaymentService paymentService,
            NotificationService notificationService) {

        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    public void placeOrder(String productName, double amount) {

        System.out.println("\nPlacing order for: " + productName);

        paymentService.pay(amount);

        notificationService.sendNotification(productName);

        System.out.println("Order completed successfully!");
    }

}