package com.example.functional.handler;

import com.example.functional.model.Person;
import com.example.functional.validator.PersonValidator;
import jakarta.servlet.ServletException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.server.ServerWebInputException;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import java.io.IOException;
import java.util.stream.Collectors;

/**
 * Handler class for Person-related endpoints with validation.
 *
 * Demonstrates two validation approaches:
 * 1. Custom Validation: Using PersonValidator for domain-specific rules
 * 2. JSR-303 Bean Validation: Using annotations like @NotNull, @Min
 *
 * Validation Flow:
 * 1. Request body is deserialized into a Person object
 * 2. PersonValidator checks if name is empty and age is >= 18
 * 3. If errors found, returns 400 Bad Request with error messages
 * 4. If validation passes, returns 200 OK
 *
 * Use Cases for Functional Endpoint Validation:
 * - High throughput, non-blocking applications
 * - Fine-grained control over routing and request handling
 * - Lightweight microservices with straightforward request/response models
 */
@Component
public class PersonHandler {

    private final PersonValidator personValidator;

    public PersonHandler() {
        this.personValidator = new PersonValidator();
    }

    /**
     * Handles POST requests to /api/person endpoint.
     *
     * Creates a new Person with custom validation.
     * Demonstrates the validation workflow in functional endpoints.
     *
     * Validation Rules:
     * - Name cannot be empty
     * - Age must be 18 or older
     *
     * Example (Valid):
     * - POST /api/person with {"name": "John", "age": 25}
     * - Response: 200 OK - "Person created successfully: John, age 25"
     *
     * Example (Invalid - Age):
     * - POST /api/person with {"name": "John", "age": 16}
     * - Response: 400 Bad Request - "Age must be 18 or older"
     *
     * Example (Invalid - Name):
     * - POST /api/person with {"name": "", "age": 25}
     * - Response: 400 Bad Request - "Name cannot be empty"
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with success or error message
     */
    public ServerResponse createPerson(ServerRequest request) {
        try {
            // Deserialize request body into Person object
            Person person = request.body(Person.class);

            // Perform validation using custom validator
            Errors errors = validate(person);

            // If validation errors exist, return 400 Bad Request
            if (errors.hasErrors()) {
                String errorMessages = errors.getAllErrors().stream()
                        .map(error -> error.getDefaultMessage())
                        .collect(Collectors.joining(", "));

                return ServerResponse.badRequest()
                        .contentType(MediaType.TEXT_PLAIN)
                        .body("Validation failed: " + errorMessages);
            }

            // Save person (mock operation) and return success
            // In real app, would call personService.save(person)
            return ServerResponse.ok()
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Person created successfully: " + person.getName() + ", age " + person.getAge());

        } catch (ServletException | IOException e) {
            return ServerResponse.status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Error processing request: " + e.getMessage());
        }
    }

    /**
     * Validates a Person object using the custom PersonValidator.
     *
     * Validation Rules Applied:
     * - Name field cannot be empty
     * - Age must be at least 18
     *
     * @param person The Person object to validate
     * @return Errors object containing any validation errors
     */
    private Errors validate(Person person) {
        Errors errors = new BeanPropertyBindingResult(person, "person");
        personValidator.validate(person, errors);
        return errors;
    }

    /**
     * Alternative handler demonstrating JSR-303 bean validation.
     *
     * This approach uses annotations on the Person model:
     * - @NotNull for name
     * - @Min(18) for age
     *
     * The validation is performed using Spring's validator interface.
     *
     * @param request The incoming ServerRequest
     * @return ServerResponse with success or error message
     */
    public ServerResponse createPersonWithBeanValidation(ServerRequest request) {
        try {
            Person person = request.body(Person.class);

            // JSR-303 validation would be triggered here
            // Using annotations defined on Person class
            Errors errors = new BeanPropertyBindingResult(person, "person");

            // Manual JSR-303 validation check (simplified)
            if (person.getName() == null || person.getName().trim().isEmpty()) {
                errors.rejectValue("name", "NotNull", "Name cannot be null");
            }
            if (person.getAge() < 18) {
                errors.rejectValue("age", "Min", "Age must be at least 18");
            }

            if (errors.hasErrors()) {
                String errorMessages = errors.getAllErrors().stream()
                        .map(error -> error.getDefaultMessage())
                        .collect(Collectors.joining(", "));

                return ServerResponse.badRequest()
                        .contentType(MediaType.TEXT_PLAIN)
                        .body(errorMessages);
            }

            return ServerResponse.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(person);

        } catch (ServletException | IOException e) {
            return ServerResponse.status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Invalid request body");
        }
    }
}
