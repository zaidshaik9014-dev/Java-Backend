package in.codermarmy;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import in.codermarmy.payment.PaymentService;

/**
 *
 * @author shaik zaid
 */

@Component 
public class OrderService {
 
    private PaymentService paymentService;

    //Dependency Injection Using Constructor 
    // mostly recommended
    //and if we have only one constructor, we dont need to write the autowire
    // @Autowired 
    public OrderService(@Qualifier("up") PaymentService paymentService) {
        this.paymentService = paymentService;
    } 

    // Dependency Injection using setter
    // @Autowired 
    // public void setPaymentService(PaymentService paymentService) {
    //     this.paymentService = paymentService;
    // }

    public void placeOrder() {

        paymentService.pay();

        System.out.println("Order placed!");
    }
}
