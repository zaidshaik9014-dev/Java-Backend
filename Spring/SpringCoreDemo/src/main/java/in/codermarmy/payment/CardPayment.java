/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package in.codermarmy.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 *
 * @author shaik zaid
 */
@Component
@Qualifier("cp")
public class CardPayment implements PaymentService{
    @Override 
    public void pay() {
        System.out.println("Paying via card");
    }
}
