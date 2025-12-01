package com.example.my_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    String welcomeMsg() {
        return "Enabling Dependency Injections!";
    }
}
