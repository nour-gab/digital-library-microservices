package com.library.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route to User Service
                .route("user-service", r -> r.path("/api/users/**")
                        .uri("lb://user-service"))

                // Route to Book Service
                .route("book-service", r -> r.path("/api/books/**")
                        .uri("lb://book-service"))

                // Route to Borrow Service
                .route("borrow-service", r -> r.path("/api/borrows/**")
                        .uri("lb://borrow-service"))

                .build();
    }
}
