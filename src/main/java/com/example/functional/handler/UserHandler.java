package com.example.functional.handler;

import com.example.functional.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import java.io.IOException;

/**
 * Handler class for user-related endpoints.
 *
 * Demonstrates advanced routing features:
 * - Path variables extraction
 * - POST request handling
 * - JSON response generation
 * - Error handling for missing parameters
 *
 * In modern applications, APIs typically return JSON.
 * Spring MVC's HandlerFunction supports structured responses using POJOs
 * (Plain Old Java Objects).
 */
@Component
public class UserHandler {

    /**
     * Handles GET requests to /user/{id} endpoint.
     *
     * Demonstrates path variable extraction from URL.
     *
     * Example:
     * - GET /user/123 -> "User ID: 123"
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with user ID
     */
    public ServerResponse getUserById(ServerRequest request) {
        // Retrieve the user ID from the path variable
        String userId = request.pathVariable("id");

        return ServerResponse.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body("User ID: " + userId);
    }

    /**
     * Handles POST requests to /user endpoint.
     *
     * Demonstrates handling POST requests with form data.
     * Reads the request body and creates a user.
     *
     * Example:
     * - POST /user with body "name=Semirah&age=30"
     * - Response: "User created with data: name=Semirah&age=30"
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse confirming user creation
     */
    public ServerResponse createUser(ServerRequest request) {
        try {
            // Read the request body as a string
            String body = request.body(String.class);

            return ServerResponse.ok()
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("User created with data: " + body);

        } catch (Exception e) {
            return ServerResponse.status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Error creating user: " + e.getMessage());
        }
    }

    /**
     * Handles GET requests to /api/user endpoint.
     *
     * Returns user details as JSON, demonstrating structured response.
     * In a real application, this would fetch from a database.
     *
     * Example:
     * - GET /api/user -> {"id": 1, "name": "John Doe"}
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with JSON user data
     */
    public ServerResponse getUserJson(ServerRequest request) {
        // Create mock user data (would normally fetch from database)
        User user = new User(1L, "John Doe");

        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(user);
    }

    /**
     * Handles GET requests with error handling for missing ID.
     *
     * Demonstrates proper error handling when path variable might be missing.
     *
     * Example:
     * - GET /user/ -> "User ID is missing"
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with user data or error message
     */
    public ServerResponse getUserWithValidation(ServerRequest request) {
        try {
            String userId = request.pathVariable("id");

            if (userId == null || userId.isEmpty()) {
                return ServerResponse.badRequest()
                        .contentType(MediaType.TEXT_PLAIN)
                        .body("User ID is missing");
            }

            return ServerResponse.ok()
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("User ID: " + userId);

        } catch (IllegalArgumentException e) {
            return ServerResponse.badRequest()
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("User ID is missing");
        }
    }
}
