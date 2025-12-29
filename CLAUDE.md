# CLAUDE.md - AI Assistant Guide

## Project Overview

This is a Spring MVC Functional Endpoints demonstration project. It showcases the functional programming model as an alternative to annotation-based controllers.

## Key Architecture

### Functional vs Annotation-Based

This project uses **functional endpoints** instead of traditional annotations:

| Traditional | Functional (This Project) |
|-------------|---------------------------|
| `@RestController` | `@Component` Handler class |
| `@GetMapping` | `RouterFunction.route().GET()` |
| `@PostMapping` | `RouterFunction.route().POST()` |
| `@RequestParam` | `ServerRequest.param()` |
| `@PathVariable` | `ServerRequest.pathVariable()` |
| `ResponseEntity<T>` | `ServerResponse` |

### Core Components

1. **Handlers** (`src/main/java/.../handler/`)
   - Contain business logic
   - Accept `ServerRequest`, return `ServerResponse`
   - Annotated with `@Component`

2. **Routers** (`src/main/java/.../router/`)
   - Define route mappings
   - Annotated with `@Configuration`
   - Expose `@Bean RouterFunction<ServerResponse>`

3. **Models** (`src/main/java/.../model/`)
   - POJOs for data transfer
   - May include validation annotations

4. **Validators** (`src/main/java/.../validator/`)
   - Custom validation logic
   - Implement Spring's `Validator` interface

5. **Filters** (`src/main/java/.../filter/`)
   - Cross-cutting concerns (logging, auth)
   - Applied via `ServletFilter` or `HandlerFilterFunction`

## Common Patterns

### Creating a New Handler

```java
@Component
public class NewHandler {
    public ServerResponse handleRequest(ServerRequest request) {
        String param = request.param("key").orElse("default");
        return ServerResponse.ok()
            .contentType(MediaType.TEXT_PLAIN)
            .body("Result: " + param);
    }
}
```

### Creating a New Route

```java
@Configuration
public class NewRouter {
    @Bean
    public RouterFunction<ServerResponse> newRoute(NewHandler handler) {
        return RouterFunctions.route()
            .GET("/new-endpoint", handler::handleRequest)
            .build();
    }
}
```

### Adding Filters to Routes

```java
RouterFunctions.route()
    .GET("/protected", handler::handleProtected)
    .filter((request, next) -> {
        // Pre-processing
        if (!isAuthenticated(request)) {
            return ServerResponse.status(HttpStatus.UNAUTHORIZED).build();
        }
        return next.handle(request);
    })
    .build();
```

## Important Classes

| Class | Purpose |
|-------|---------|
| `ServerRequest` | Immutable HTTP request wrapper |
| `ServerResponse` | Immutable HTTP response builder |
| `RouterFunction<T>` | Route definition |
| `RouterFunctions` | Static factory for routes |
| `RequestPredicates` | Route matching conditions |
| `HandlerFunction<T>` | Functional interface for handlers |
| `HandlerFilterFunction` | Filter for handler chains |

## Testing Approach

Handlers can be unit tested without Spring context:

```java
@Test
void testHandler() {
    ServerRequest mockRequest = mock(ServerRequest.class);
    when(mockRequest.param("name")).thenReturn(Optional.of("Test"));

    ServerResponse response = handler.handleGreeting(mockRequest);

    assertEquals(HttpStatus.OK, response.statusCode());
}
```

## Build Commands

```bash
# Run application
mvn spring-boot:run

# Run tests
mvn test

# Package JAR
mvn clean package

# Skip tests during build
mvn package -DskipTests
```

## Configuration Files

- `application.properties` - Server and app configuration
- `pom.xml` - Maven dependencies and build config

## Dependencies

Essential dependencies for functional endpoints:
- `spring-boot-starter-web` - Core web functionality
- `spring-boot-starter-validation` - JSR-303 validation
- `spring-boot-starter-test` - Testing support

## When Modifying This Project

1. **Adding Endpoints**: Create handler method first, then add route
2. **Adding Validation**: Use `PersonValidator` pattern or JSR-303 annotations
3. **Adding Filters**: Choose between servlet filters (global) or handler filters (route-specific)
4. **Changing Server**: Exclude Tomcat, add Jetty/Undertow dependency

## Common Issues

1. **Route not found**: Ensure router bean is properly annotated with `@Bean`
2. **Handler not injected**: Verify `@Component` annotation on handler
3. **Validation not working**: Check validator is called in handler method
4. **Filter not applied**: Verify filter order and registration

## Coffee Shop Analogy (from course)

- **HandlerFunction** = Barista (handles the order)
- **ServerRequest** = Order sheet (customer's request, immutable)
- **ServerResponse** = Coffee (prepared response, immutable)
- **RouterFunction** = Menu routing (which barista handles which order)
