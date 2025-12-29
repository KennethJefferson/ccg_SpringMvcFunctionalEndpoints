# Changelog

All notable changes to the Spring MVC Functional Endpoints project.

## [1.0.0] - 2024-01-15

### Added
- Initial project structure with Maven build
- **HandlerFunction implementations:**
  - `GreetingHandler` - Basic greeting with query parameters
  - `WeatherHandler` - Weather API demonstration
  - `UserHandler` - User management with path variables and JSON
  - `PersonHandler` - Person creation with validation

- **RouterFunction configurations:**
  - `GreetingRouter` - Routes for greeting and farewell
  - `WeatherRouter` - Weather endpoint routing
  - `UserRouter` - User CRUD routing
  - `PersonRouter` - Person API with validation

- **Validation:**
  - `PersonValidator` - Custom validation for Person objects
  - JSR-303 Bean Validation integration with `@NotNull`, `@Min`

- **Filtering:**
  - `LoggingFilter` - Request/response logging
  - `AuthenticationFilter` - Token-based authentication example

- **Models:**
  - `User` - Basic user model with id and name
  - `Person` - Person model with validation annotations

- **Static Resources:**
  - CSS and JavaScript directory structure
  - Resource versioning configuration

- **Documentation:**
  - README.md with project overview
  - USAGE.md with detailed examples
  - CLAUDE.md for AI assistant guidance

### Technical Details

- Spring Boot 3.4.0
- Spring MVC 6.x functional endpoints
- Java 17 baseline
- JUnit 5 for testing
- Embedded Tomcat server (default)

### API Endpoints

| Method | Path | Handler |
|--------|------|---------|
| GET | `/greeting` | GreetingHandler::handleGreeting |
| GET | `/farewell` | GreetingHandler::handleFarewell |
| GET | `/weather` | WeatherHandler::getWeather |
| GET | `/user/{id}` | UserHandler::getUserById |
| POST | `/user` | UserHandler::createUser |
| GET | `/api/user` | UserHandler::getUserJson |
| POST | `/api/person` | PersonHandler::createPerson |

### Concepts Demonstrated

1. **ServerRequest** - Immutable HTTP request representation
2. **ServerResponse** - Immutable HTTP response builder
3. **RouterFunction** - Functional route mapping
4. **RequestPredicates** - Route matching conditions
5. **HandlerFunction** - Request processing logic
6. **HandlerFilterFunction** - Before/After filters

## Future Roadmap

### [1.1.0] - Planned
- Add reactive WebFlux examples
- Implement rate limiting filter
- Add OpenAPI documentation
- Database integration examples

### [1.2.0] - Planned
- OAuth2 authentication integration
- Caching with Redis
- Metrics and monitoring
- Docker containerization
