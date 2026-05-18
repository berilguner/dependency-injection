package com.beril.spring;

public class StripePaymentService implements PaymentService{

    @Override
    public void processPayment(double amount){ //kredi karti bilgileri gibi odeme bilgilerini kapsayan bir odeme nesnesi gecirmemiz gerekir. basit bir parametre ekledik.
        System.out.println("STRIPE");
        System.out.println("Amount: " + amount);

    }
}
