package com.codingshuttle.module1Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

	@Autowired
	PaymentService paymentServiceobj1;


	@Autowired
	PaymentService paymentServiceobj2;


	@Autowired
	PaymentService paymentServiceobj;
	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);
	}



	@Override
	public void run(String... args) throws Exception {

		System.out.println(paymentServiceobj1.hashCode());
		System.out.println(paymentServiceobj2.hashCode());
			paymentServiceobj1.pay();
			paymentServiceobj2.pay();

			if(paymentServiceobj1.hashCode() == paymentServiceobj2.hashCode())
			{
				System.out.println("Same");
			}
			else{
				System.out.println("Not Same");
			}
		}


}
