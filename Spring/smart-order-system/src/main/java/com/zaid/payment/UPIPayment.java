/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.zaid.payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component 
@Primary 
public class UPIPayment implements PaymentService{

    @Override 
    public void pay(double amount) {
        System.out.println("Processing UPI payment of Rs. " + amount);
    }
}
