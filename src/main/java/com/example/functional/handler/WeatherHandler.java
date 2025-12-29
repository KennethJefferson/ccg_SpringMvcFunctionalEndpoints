package com.example.functional.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

/**
 * Handler class for weather-related endpoints.
 *
 * Demonstrates another functional endpoint example where users can
 * check the weather in their city using query parameters.
 *
 * Flow:
 * 1. User Request: User accesses /weather?city=Seattle
 * 2. Router captures request and passes to WeatherHandler
 * 3. Request Processing: ServerRequest.param("city") extracts the city name
 * 4. Handler constructs a custom response message
 * 5. Response Generation: ServerResponse.ok().body() sends 200 OK with weather info
 */
@Component
public class WeatherHandler {

    /**
     * Handles GET requests to /weather endpoint.
     *
     * Extracts the 'city' query parameter and returns mock weather information.
     * In a real application, this would call a weather API service.
     *
     * Example:
     * - GET /weather?city=Seattle -> "The weather in Seattle is sunny with a chance of rain."
     * - GET /weather -> "The weather in Unknown is currently unavailable."
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with weather information
     */
    public ServerResponse getWeather(ServerRequest request) {
        // Extract the 'city' query parameter from the request
        String city = request.param("city").orElse("Unknown");

        // Construct a weather message (mock data - would normally call API)
        String weatherMessage = buildWeatherMessage(city);

        // Return a 200 OK response with the weather message as the body
        return ServerResponse.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(weatherMessage);
    }

    /**
     * Builds a mock weather message for the given city.
     *
     * In a production application, this method would:
     * - Call an external weather API (OpenWeatherMap, etc.)
     * - Handle API errors gracefully
     * - Cache results for performance
     *
     * @param city The city to get weather for
     * @return A formatted weather message
     */
    private String buildWeatherMessage(String city) {
        if ("Unknown".equals(city)) {
            return "Please provide a city parameter. Example: /weather?city=Seattle";
        }

        // Mock weather data based on city (for demonstration)
        return switch (city.toLowerCase()) {
            case "seattle" -> "The weather in Seattle is cloudy with a chance of rain. Temperature: 55°F";
            case "los angeles", "la" -> "The weather in Los Angeles is sunny and warm. Temperature: 75°F";
            case "new york", "nyc" -> "The weather in New York is partly cloudy. Temperature: 62°F";
            case "chicago" -> "The weather in Chicago is windy and cool. Temperature: 48°F";
            case "miami" -> "The weather in Miami is hot and humid. Temperature: 85°F";
            default -> "The weather in " + city + " is sunny with a chance of rain. Temperature: 68°F";
        };
    }
}
