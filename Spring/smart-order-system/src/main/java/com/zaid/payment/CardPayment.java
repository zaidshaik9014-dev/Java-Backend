/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.zaid.payment;

import org.springframework.stereotype.Component;

@Component 
public class CardPayment implements PaymentService{

    @Override 
    public void pay(double amount) {
        System.out.println("Processing Card Payment of Rs. " + amount);
    }

}
