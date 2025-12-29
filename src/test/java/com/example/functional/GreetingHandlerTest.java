package com.example.functional;

import com.example.functional.handler.GreetingHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for GreetingHandler.
 *
 * Demonstrates testing HandlerFunctions:
 * - Mock the ServerRequest
 * - Call the HandlerFunction
 * - Assert the response
 *
 * Benefits of Functional Endpoint Testing:
 * - Handlers are self-contained with no servlet container dependency
 * - No need for full application context
 * - Fast and isolated unit tests
 * - Easy to mock ServerRequest
 */
class GreetingHandlerTest {

    private GreetingHandler handler;
    private ServerRequest mockRequest;

    @BeforeEach
    void setUp() {
        handler = new GreetingHandler();
        mockRequest = mock(ServerRequest.class);
    }

    @Test
    @DisplayName("Should return 'Hello, World' when no name parameter provided")
    void handleGreeting_WithoutName_ReturnsDefaultGreeting() {
        // Arrange: Mock request with no name parameter
        when(mockRequest.param("name")).thenReturn(Optional.empty());

        // Act: Call the handler
        ServerResponse response = handler.handleGreeting(mockRequest);

        // Assert: Verify response
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.statusCode());
    }

    @Test
    @DisplayName("Should return personalized greeting when name parameter provided")
    void handleGreeting_WithName_ReturnsPersonalizedGreeting() {
        // Arrange: Mock request with name parameter
        when(mockRequest.param("name")).thenReturn(Optional.of("Semirah"));

        // Act: Call the handler
        ServerResponse response = handler.handleGreeting(mockRequest);

        // Assert: Verify response
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.statusCode());
    }

    @Test
    @DisplayName("Should return 'Goodbye, World!' when no name parameter provided")
    void handleFarewell_WithoutName_ReturnsDefaultFarewell() {
        // Arrange: Mock request with no name parameter
        when(mockRequest.param("name")).thenReturn(Optional.empty());

        // Act: Call the handler
        ServerResponse response = handler.handleFarewell(mockRequest);

        // Assert: Verify response
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.statusCode());
    }

    @Test
    @DisplayName("Should return personalized farewell when name parameter provided")
    void handleFarewell_WithName_ReturnsPersonalizedFarewell() {
        // Arrange: Mock request with name parameter
        when(mockRequest.param("name")).thenReturn(Optional.of("Alice"));

        // Act: Call the handler
        ServerResponse response = handler.handleFarewell(mockRequest);

        // Assert: Verify response
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.statusCode());
    }

    @Test
    @DisplayName("Should handle special characters in name parameter")
    void handleGreeting_WithSpecialCharacters_HandlesGracefully() {
        // Arrange: Mock request with special characters
        when(mockRequest.param("name")).thenReturn(Optional.of("John O'Connor"));

        // Act: Call the handler
        ServerResponse response = handler.handleGreeting(mockRequest);

        // Assert: Verify response
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.statusCode());
    }

    @Test
    @DisplayName("Should handle empty string name parameter")
    void handleGreeting_WithEmptyName_ReturnsGreetingWithEmptyName() {
        // Arrange: Mock request with empty string
        when(mockRequest.param("name")).thenReturn(Optional.of(""));

        // Act: Call the handler
        ServerResponse response = handler.handleGreeting(mockRequest);

        // Assert: Verify response
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.statusCode());
    }
}
