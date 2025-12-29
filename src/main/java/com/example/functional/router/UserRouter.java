package com.example.functional.router;

import com.example.functional.handler.UserHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

/**
 * Router configuration for user-related endpoints.
 *
 * Demonstrates advanced routing features:
 * - Path variables: /user/{id}
 * - Different HTTP methods: GET, POST
 * - Request predicates for HTTP method specification
 * - JSON response endpoints
 *
 * Routes Defined:
 * - GET /user/{id} -> Get user by ID (path variable)
 * - POST /user -> Create new user (form data)
 * - GET /api/user -> Get user as JSON
 */
@Configuration
public class UserRouter {

    /**
     * Defines routing for user CRUD operations.
     *
     * Demonstrates:
     * - Path variable extraction with {id}
     * - POST method handling
     * - JSON response routing
     *
     * @param handler The UserHandler bean to handle requests
     * @return RouterFunction that maps user requests to handlers
     */
    @Bean
    public RouterFunction<ServerResponse> userRoute(UserHandler handler) {
        return RouterFunctions.route()
                // GET /user/{id} - Retrieve user by ID (path variable)
                .GET("/user/{id}", handler::getUserById)

                // POST /user - Create a new user (form data)
                .POST("/user", RequestPredicates.contentType(MediaType.APPLICATION_FORM_URLENCODED),
                        handler::createUser)

                // GET /api/user - Get user details as JSON
                .GET("/api/user", handler::getUserJson)

                // GET /user/validate/{id} - Get user with validation
                .GET("/user/validate/{id}", handler::getUserWithValidation)

                .build();
    }

    /**
     * Alternative: Filtered user routes with authentication.
     *
     * This example shows how to add a filter to routes for
     * authentication or logging purposes.
     *
     * The filter is applied BEFORE the handler processes the request.
     *
     * @param handler The UserHandler bean
     * @return RouterFunction with authentication filter
     */
    @Bean
    public RouterFunction<ServerResponse> secureUserRoute(UserHandler handler) {
        return RouterFunctions.route()
                .GET("/secure/user/{id}", handler::getUserById)
                // Add before filter for logging
                .before(request -> {
                    System.out.println("Incoming request to: " + request.uri());
                    return request;
                })
                // Add after filter for response logging
                .after((request, response) -> {
                    System.out.println("Response status: " + response.statusCode());
                    return response;
                })
                .build();
    }
}
