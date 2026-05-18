package com.beril.spring;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private PaymentService paymentService;

    public OrderService(PaymentService paymentService){ //ödeme servisi nesnesi alıyoruz. constructor
        this.paymentService = paymentService;

    }
    public void placeOrder(){
        paymentService.processPayment(10l);

    }
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
