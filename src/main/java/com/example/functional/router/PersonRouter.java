package com.example.functional.router;

import com.example.functional.handler.PersonHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

/**
 * Router configuration for person-related endpoints with validation.
 *
 * Demonstrates validation in functional endpoints:
 * - Custom validator (PersonValidator)
 * - JSR-303 Bean Validation
 * - Request body processing
 *
 * Routes Defined:
 * - POST /api/person -> Create person with custom validation
 * - POST /api/person/validate -> Create person with JSR-303 validation
 */
@Configuration
public class PersonRouter {

    /**
     * Defines routing for person creation with validation.
     *
     * Both routes accept JSON content and perform validation
     * before creating the person.
     *
     * @param handler The PersonHandler bean to handle requests
     * @return RouterFunction that maps person requests to handlers
     */
    @Bean
    public RouterFunction<ServerResponse> personRoute(PersonHandler handler) {
        return RouterFunctions.route()
                // POST /api/person - Create person with custom validation
                .POST("/api/person",
                        RequestPredicates.contentType(MediaType.APPLICATION_JSON),
                        handler::createPerson)

                // POST /api/person/validate - Create person with JSR-303 validation
                .POST("/api/person/validate",
                        RequestPredicates.contentType(MediaType.APPLICATION_JSON),
                        handler::createPersonWithBeanValidation)

                .build();
    }
}
