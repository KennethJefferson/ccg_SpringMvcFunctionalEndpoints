package com.example.functional.router;

import com.example.functional.handler.GreetingHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

/**
 * Router configuration for greeting-related endpoints.
 *
 * This class maps incoming requests to the appropriate HandlerFunctions
 * in GreetingHandler using RouterFunction.
 *
 * RouterFunction acts as a declarative router, similar to annotation-based
 * mappings like @RequestMapping, but using functional programming constructs.
 *
 * Flow:
 * 1. Request Processing: Client sends GET request to /greeting?name=Semirah
 * 2. RouterFunction routes the request to GreetingHandler.greeting method
 * 3. Handler Execution: Handler extracts name query parameter from ServerRequest
 *    - If name not provided, defaults to "World"
 * 4. Response: ServerResponse.ok().body() sends 200 OK with "Hello, Semirah"
 */
@Configuration
public class GreetingRouter {

    /**
     * Defines the routing for greeting and farewell endpoints.
     *
     * This bean configures two routes:
     * - GET /greeting -> GreetingHandler::handleGreeting
     * - GET /farewell -> GreetingHandler::handleFarewell
     *
     * @param handler The GreetingHandler bean to handle requests
     * @return RouterFunction that maps requests to handlers
     */
    @Bean
    public RouterFunction<ServerResponse> greetingRoute(GreetingHandler handler) {
        return RouterFunctions.route()
                // Route GET /greeting to handleGreeting method
                .GET("/greeting", handler::handleGreeting)
                // Route GET /farewell to handleFarewell method
                .GET("/farewell", handler::handleFarewell)
                .build();
    }

    /**
     * Alternative routing with predicate matching.
     *
     * This example shows how to use RequestPredicates to add
     * additional conditions for route matching, such as:
     * - Accept header matching (JSON, XML, etc.)
     * - Content-Type matching
     * - Custom predicates
     *
     * Routes will only match if Accept header is application/json.
     *
     * @param handler The GreetingHandler bean
     * @return RouterFunction with predicate-based routing
     */
    @Bean
    public RouterFunction<ServerResponse> greetingRouteWithPredicates(GreetingHandler handler) {
        return RouterFunctions.route()
                // Route only matches when Accept header is application/json
                .GET("/api/greeting",
                        RequestPredicates.accept(MediaType.APPLICATION_JSON),
                        handler::handleGreeting)
                .GET("/api/farewell",
                        RequestPredicates.accept(MediaType.APPLICATION_JSON),
                        handler::handleFarewell)
                .build();
    }
}
