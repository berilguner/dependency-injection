package com.beril.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		 ApplicationContext context = SpringApplication.run(Application.class, args);
		 var orderService = context.getBean(OrderService.class); //nesneleri manuelol olarak olusturmak ve bagımlılıkları enjekte etmek yerine springin bunu bizim icin yapmasını saglıyoruz.
		 orderService.placeOrder();

	/*	var orderService = new OrderService(new StripePaymentService());
		orderService.placeOrder();

		var orderServicePaypal = new OrderService(new PayPalPaymentService());
		orderServicePaypal.placeOrder();

	 */

	}

}
