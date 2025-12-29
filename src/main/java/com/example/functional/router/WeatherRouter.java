package com.example.functional.router;

import com.example.functional.handler.WeatherHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

/**
 * Router configuration for weather-related endpoints.
 *
 * Maps the /weather endpoint to WeatherHandler.
 *
 * Example flow:
 * 1. User accesses /weather?city=Seattle
 * 2. This router captures the request and passes to WeatherHandler
 * 3. Handler extracts city parameter and constructs response
 * 4. Returns 200 OK with weather information
 */
@Configuration
public class WeatherRouter {

    /**
     * Defines routing for the weather endpoint.
     *
     * Route: GET /weather -> WeatherHandler::getWeather
     *
     * @param handler The WeatherHandler bean to handle requests
     * @return RouterFunction that maps /weather requests to handler
     */
    @Bean
    public RouterFunction<ServerResponse> weatherRoute(WeatherHandler handler) {
        return RouterFunctions.route()
                .GET("/weather", handler::getWeather)
                .build();
    }
}
