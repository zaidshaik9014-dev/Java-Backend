package com.zaid;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.zaid.payment.UserService;

public class Main {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        //get bean by name or id
        //OrderService orderService = (OrderService) context.getBean("orderService");

        //get bean by type
        //OrderService orderService = context.getBean(OrderService.class);

        // OrderService orderService = context.getBean("orderService", OrderService.class);

        // orderService.placeOrder();

        UserService user = context.getBean(UserService.class);

        context.close();

    }
}
