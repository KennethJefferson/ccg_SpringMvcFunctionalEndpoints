package com.example.functional;

import com.example.functional.handler.GreetingHandler;
import com.example.functional.handler.WeatherHandler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Main Spring Boot Application class for Functional Endpoints demonstration.
 *
 * This application showcases the functional programming model in Spring MVC,
 * using HandlerFunction, ServerRequest, ServerResponse, and RouterFunction
 * instead of traditional annotation-based controllers.
 *
 * Key Concepts:
 * - HandlerFunction: Represents the logic to handle a request (like a barista)
 * - ServerRequest: Immutable incoming HTTP request (like the order sheet)
 * - ServerResponse: Immutable outgoing HTTP response (like the prepared coffee)
 * - RouterFunction: Maps requests to handler functions (like menu routing)
 */
@SpringBootApplication
public class FunctionalEndpointsApplication {

    public static void main(String[] args) {
        SpringApplication.run(FunctionalEndpointsApplication.class, args);
    }

    /**
     * Bean definition for GreetingHandler.
     * Makes the handler available in the Spring context for injection into routers.
     */
    @Bean
    public GreetingHandler greetingHandler() {
        return new GreetingHandler();
    }

    /**
     * Bean definition for WeatherHandler.
     * Demonstrates another handler for weather-related endpoints.
     */
    @Bean
    public WeatherHandler weatherHandler() {
        return new WeatherHandler();
    }
}
