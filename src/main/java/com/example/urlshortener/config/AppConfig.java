package com.example.urlshortener.config;

import com.example.urlshortener.util.ShortCodeGenerator;
import org.springframework.context.annotation.*;

@Configuration
public class AppConfig {
    @Bean
    public ShortCodeGenerator shortCodeGenerator() {
        return new ShortCodeGenerator();
    }
}
