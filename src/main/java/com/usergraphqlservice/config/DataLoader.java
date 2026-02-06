package com.usergraphqlservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.usergraphqlservice.service.UserService;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class DataLoader {
    private final UserService service;

    @Bean
    CommandLineRunner load(){
        return args -> {
            service.create("Leane", "John@gmail.com");
            service.create("Leane2", "Jason@gmail.com");
        };
    }
}
