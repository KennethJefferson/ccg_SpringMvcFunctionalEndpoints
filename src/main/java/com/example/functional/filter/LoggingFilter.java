package com.example.functional.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Global logging filter for all requests and responses.
 *
 * Servlet filters are registered as beans and automatically applied
 * to all incoming requests in Spring MVC applications.
 *
 * This filter demonstrates:
 * - Request logging (URI, method, headers)
 * - Response logging (status code)
 * - Global scope: applies to all endpoints by default
 * - Order control: @Order sets execution priority
 *
 * Real World Use Cases:
 * - Track user activity for analytics
 * - Debug request/response flow
 * - Monitor traffic patterns
 * - Identify popular endpoints
 */
@Component
@Order(1) // Execute before other filters
public class LoggingFilter implements Filter {

    /**
     * Filters each request and response, logging relevant information.
     *
     * Flow:
     * 1. Log incoming request details
     * 2. Pass request to next filter or handler
     * 3. Log response status after processing
     *
     * @param request  The incoming servlet request
     * @param response The outgoing servlet response
     * @param chain    The filter chain to continue processing
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Log incoming request
        logRequest(httpRequest);

        // Record start time for performance tracking
        long startTime = System.currentTimeMillis();

        // Pass the request to the next filter or handler
        chain.doFilter(request, response);

        // Calculate processing time
        long duration = System.currentTimeMillis() - startTime;

        // Log response
        logResponse(httpRequest, httpResponse, duration);
    }

    /**
     * Logs incoming request details.
     *
     * @param request The HTTP request to log
     */
    private void logRequest(HttpServletRequest request) {
        System.out.println("=== INCOMING REQUEST ===");
        System.out.println("Method: " + request.getMethod());
        System.out.println("URI: " + request.getRequestURI());
        System.out.println("Query String: " + request.getQueryString());
        System.out.println("Remote Address: " + request.getRemoteAddr());
        System.out.println("========================");
    }

    /**
     * Logs outgoing response details.
     *
     * @param request  The original HTTP request
     * @param response The HTTP response to log
     * @param duration The time taken to process the request in milliseconds
     */
    private void logResponse(HttpServletRequest request, HttpServletResponse response, long duration) {
        System.out.println("=== OUTGOING RESPONSE ===");
        System.out.println("URI: " + request.getRequestURI());
        System.out.println("Status: " + response.getStatus());
        System.out.println("Duration: " + duration + "ms");
        System.out.println("=========================");
    }
}
