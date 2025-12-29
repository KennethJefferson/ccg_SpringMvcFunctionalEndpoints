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
 * Authentication filter for protected endpoints.
 *
 * Demonstrates authentication as a cross-cutting concern
 * using servlet filters.
 *
 * This filter:
 * - Checks for valid Authorization header
 * - Blocks unauthorized access with 401 response
 * - Allows public endpoints to pass through
 *
 * Real World Use Cases:
 * - Protect sensitive endpoints (account, orders)
 * - Token-based authentication (JWT, OAuth)
 * - API key validation
 * - Rate limiting by user
 *
 * Note: This is a simplified example. Production applications
 * should use Spring Security for robust authentication.
 */
@Component
@Order(2) // Execute after LoggingFilter
public class AuthenticationFilter implements Filter {

    // Endpoints that don't require authentication
    private static final String[] PUBLIC_PATHS = {
            "/greeting",
            "/farewell",
            "/weather",
            "/api/user"
    };

    /**
     * Filters requests to check for valid authentication.
     *
     * Flow:
     * 1. Check if endpoint is public (bypass auth)
     * 2. Check for Authorization header
     * 3. Validate the token
     * 4. Return 401 if invalid, continue if valid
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

        String requestUri = httpRequest.getRequestURI();

        // Skip authentication for public endpoints
        if (isPublicPath(requestUri)) {
            chain.doFilter(request, response);
            return;
        }

        // Check for Authorization header
        String authHeader = httpRequest.getHeader("Authorization");

        if (authHeader == null || !isValidToken(authHeader)) {
            // Return 401 Unauthorized
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpResponse.setContentType("text/plain");
            httpResponse.getWriter().write("Unauthorized: Missing or invalid authentication token");
            return;
        }

        // Token is valid, continue processing
        chain.doFilter(request, response);
    }

    /**
     * Checks if the request path is in the public paths list.
     *
     * @param path The request URI path
     * @return true if the path is public, false otherwise
     */
    private boolean isPublicPath(String path) {
        for (String publicPath : PUBLIC_PATHS) {
            if (path.startsWith(publicPath)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validates the authentication token.
     *
     * In a real application, this would:
     * - Decode JWT token
     * - Verify signature
     * - Check expiration
     * - Validate claims
     *
     * @param authHeader The Authorization header value
     * @return true if token is valid, false otherwise
     */
    private boolean isValidToken(String authHeader) {
        // Simplified validation - check for Bearer token format
        // In production, use proper JWT validation
        return authHeader.startsWith("Bearer ") && authHeader.length() > 10;
    }
}
