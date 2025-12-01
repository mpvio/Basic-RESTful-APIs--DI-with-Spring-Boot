package com.example.my_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public String welcomeMsg() {
        return "Welcome to this example!";
    }
}
