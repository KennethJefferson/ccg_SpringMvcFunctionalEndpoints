# Spring MVC Functional Endpoints

A comprehensive demonstration of Spring MVC's functional programming model using HandlerFunction, ServerRequest/ServerResponse, and RouterFunction for request routing.

## Overview

This project showcases the alternative approach to traditional annotation-based Spring MVC controllers. Instead of using `@RestController`, `@GetMapping`, and `@PostMapping` annotations, this project leverages functional programming concepts to define request handling and routing logic in a more declarative and concise manner.

## Key Concepts

### HandlerFunction
Represents the logic to handle a request. Similar to the body of a request mapping method, but written as a function. It processes a `ServerRequest` and returns a `ServerResponse`.

### RouterFunction
Maps incoming server requests to appropriate handler functions. Acts as a declarative router, similar to annotation-based mappings.

### RequestPredicates
Used to match routes based on HTTP methods (GET, POST, PUT, DELETE), paths, headers, and other request properties. Can be chained to define complex routing logic.

### ServerRequest / ServerResponse
- **ServerRequest**: Immutable interface representing the incoming HTTP request
- **ServerResponse**: Immutable interface representing the outgoing HTTP response

## Features

- Greeting endpoint with query parameter handling
- Farewell endpoint demonstration
- Weather API example with functional endpoints
- User management with path variables and JSON responses
- Custom validation using PersonValidator
- JSR-303 Bean Validation integration
- Request/Response filtering (before, after, custom)
- Static resource serving with versioning
- Predicate-based routing

## Tech Stack

- Java 17+
- Spring Boot 3.4.x
- Spring MVC 6.x
- Maven
- JUnit 5

## Project Structure

```
src/
├── main/
│   ├── java/com/example/functional/
│   │   ├── FunctionalEndpointsApplication.java
│   │   ├── handler/
│   │   │   ├── GreetingHandler.java
│   │   │   ├── WeatherHandler.java
│   │   │   ├── UserHandler.java
│   │   │   └── PersonHandler.java
│   │   ├── router/
│   │   │   ├── GreetingRouter.java
│   │   │   ├── WeatherRouter.java
│   │   │   ├── UserRouter.java
│   │   │   └── PersonRouter.java
│   │   ├── model/
│   │   │   ├── User.java
│   │   │   └── Person.java
│   │   ├── validator/
│   │   │   └── PersonValidator.java
│   │   └── filter/
│   │       ├── LoggingFilter.java
│   │       └── AuthenticationFilter.java
│   └── resources/
│       ├── application.properties
│       └── static/
│           ├── css/
│           └── js/
└── test/
    └── java/com/example/functional/
        └── GreetingHandlerTest.java
```

## Benefits of Functional Endpoints

1. **Declarative Style**: Uses Java 8+ features like Lambdas and method references
2. **Immutability**: ServerRequest and ServerResponse are immutable
3. **Flexibility**: Easy composition of multiple router functions
4. **Improved Testability**: Test routes independently without servlet container
5. **No Annotation Overhead**: Cleaner, more explicit routing logic

## Quick Start

1. Clone the repository
2. Navigate to project directory
3. Run with Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Access endpoints at `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/greeting?name={name}` | Returns greeting message |
| GET | `/farewell?name={name}` | Returns farewell message |
| GET | `/weather?city={city}` | Returns weather info |
| GET | `/user/{id}` | Returns user by ID (JSON) |
| POST | `/user` | Creates new user |
| GET | `/api/user` | Returns user details (JSON) |
| POST | `/api/person` | Creates person with validation |

## Comparison: Annotation vs Functional

### Annotation-Based (Traditional)
```java
@RestController
public class GreetingController {
    @GetMapping("/greeting")
    public String greeting(@RequestParam String name) {
        return "Hello, " + name;
    }
}
```

### Functional (This Project)
```java
@Component
public class GreetingHandler {
    public ServerResponse handleGreeting(ServerRequest request) {
        String name = request.param("name").orElse("World");
        return ServerResponse.ok().body("Hello, " + name);
    }
}
```

## License

MIT License

## References

- [Spring Framework Documentation](https://docs.spring.io/spring-framework/reference/)
- [Building Stateless Applications (LinkedIn Learning)](https://www.linkedin.com/learning/)
