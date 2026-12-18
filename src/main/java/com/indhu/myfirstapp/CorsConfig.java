package com.indhu.myfirstapp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// ============================================================
//  WHO MAY CALL THIS SERVER (CORS)
//  Browsers only let a web page call a server on another address
//  if that server says the page is allowed. This file gives that
//  permission to the web addresses listed in application.properties
//  (app.allowed-origins). Every other website is refused.
// ============================================================
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    // The list of allowed web addresses, separated by commas.
    @Value("${app.allowed-origins}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "OPTIONS")
                .allowedHeaders("Content-Type");
    }
}
