package com.example.functional.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

/**
 * Handler class for greeting-related endpoints.
 *
 * This class contains the logic for processing greeting and farewell requests.
 * Each method (handler function) takes a ServerRequest and returns a ServerResponse.
 *
 * Coffee Shop Analogy:
 * - This class is like the BARISTA who prepares your order
 * - ServerRequest is the ORDER SHEET (immutable, what the customer wants)
 * - ServerResponse is the COFFEE (immutable, what the barista prepared)
 *
 * Benefits of Handler Functions:
 * - Conciseness: Routing logic and handlers are cleaner and more centralized
 * - Immutability: Both ServerRequest and ServerResponse are immutable
 * - Testability: Self-contained handlers are easy to unit test
 */
@Component
public class GreetingHandler {

    /**
     * Handles GET requests to /greeting endpoint.
     *
     * Extracts the 'name' query parameter from the request,
     * defaults to "World" if not provided.
     *
     * Example:
     * - GET /greeting?name=Semirah -> "Hello, Semirah"
     * - GET /greeting -> "Hello, World"
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with greeting message
     */
    public ServerResponse handleGreeting(ServerRequest request) {
        // Extract the 'name' query parameter, default to "World" if not present
        String name = request.param("name").orElse("World");

        // Create and return a 200 OK response with the greeting message
        return ServerResponse.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body("Hello, " + name);
    }

    /**
     * Handles GET requests to /farewell endpoint.
     *
     * Similar to handleGreeting, but returns a farewell message.
     *
     * Example:
     * - GET /farewell?name=Alice -> "Goodbye, Alice!"
     * - GET /farewell -> "Goodbye, World!"
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with farewell message
     */
    public ServerResponse handleFarewell(ServerRequest request) {
        // Extract the 'name' query parameter, default to "World" if not present
        String name = request.param("name").orElse("World");

        // Create and return a 200 OK response with the farewell message
        return ServerResponse.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body("Goodbye, " + name + "!");
    }
}
