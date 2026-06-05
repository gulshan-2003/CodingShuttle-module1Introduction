package com.codingshuttle.module1Introduction;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")
    public PaymentService paymentService()
    {
        return new PaymentService();
    }
}
