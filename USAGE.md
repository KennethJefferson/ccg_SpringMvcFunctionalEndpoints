# Usage Guide - Spring MVC Functional Endpoints

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.8+
- IDE (IntelliJ IDEA recommended)

### Running the Application

```bash
# Using Maven
mvn spring-boot:run

# Or build and run JAR
mvn clean package
java -jar target/functional-endpoints-1.0.0.jar
```

## API Examples

### 1. Greeting Endpoint

**Basic Request:**
```bash
curl http://localhost:8080/greeting
# Response: Hello, World
```

**With Name Parameter:**
```bash
curl "http://localhost:8080/greeting?name=Semirah"
# Response: Hello, Semirah
```

### 2. Farewell Endpoint

```bash
curl "http://localhost:8080/farewell?name=Alice"
# Response: Goodbye, Alice!
```

### 3. Weather Endpoint

```bash
curl "http://localhost:8080/weather?city=Seattle"
# Response: The weather in Seattle is sunny with a chance of rain.
```

### 4. User Endpoints

**Get User by ID:**
```bash
curl http://localhost:8080/user/123
# Response: User ID: 123
```

**Get User Details (JSON):**
```bash
curl http://localhost:8080/api/user
# Response: {"id": 1, "name": "John Doe"}
```

**Create User:**
```bash
curl -X POST http://localhost:8080/user \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "name=Semirah&age=30"
# Response: User created with data: name=Semirah&age=30
```

### 5. Person Validation Endpoint

**Valid Person:**
```bash
curl -X POST http://localhost:8080/api/person \
  -H "Content-Type: application/json" \
  -d '{"name": "John", "age": 25}'
# Response: 200 OK
```

**Invalid Person (Age < 18):**
```bash
curl -X POST http://localhost:8080/api/person \
  -H "Content-Type: application/json" \
  -d '{"name": "John", "age": 16}'
# Response: 400 Bad Request - Age must be 18 or older
```

**Invalid Person (Empty Name):**
```bash
curl -X POST http://localhost:8080/api/person \
  -H "Content-Type: application/json" \
  -d '{"name": "", "age": 25}'
# Response: 400 Bad Request - Name cannot be empty
```

## Configuration Options

### Changing Server Port

Edit `application.properties`:
```properties
server.port=9090
```

### Changing Context Path

```properties
server.servlet.context-path=/api
```

Access endpoints at: `http://localhost:9090/api/greeting`

### Enabling SSL

```properties
server.ssl.enabled=true
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=password
server.ssl.key-store-type=PKCS12
```

## Using Different Embedded Servers

### Switch to Jetty

Add to `pom.xml`:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <exclusions>
        <exclusion>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-tomcat</artifactId>
        </exclusion>
    </exclusions>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-jetty</artifactId>
</dependency>
```

### Switch to Undertow

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-undertow</artifactId>
</dependency>
```

## Understanding the Code

### Handler Classes

Handler classes contain the business logic for processing requests:

```java
@Component
public class GreetingHandler {

    public ServerResponse handleGreeting(ServerRequest request) {
        // Extract query parameter with default value
        String name = request.param("name").orElse("World");

        // Build and return response
        return ServerResponse.ok()
            .contentType(MediaType.TEXT_PLAIN)
            .body("Hello, " + name);
    }
}
```

### Router Classes

Router classes map HTTP requests to handler functions:

```java
@Configuration
public class GreetingRouter {

    @Bean
    public RouterFunction<ServerResponse> greetingRoute(GreetingHandler handler) {
        return RouterFunctions.route()
            .GET("/greeting", handler::handleGreeting)
            .GET("/farewell", handler::handleFarewell)
            .build();
    }
}
```

### Adding Filters

**Before Filter (Pre-processing):**
```java
.filter((request, next) -> {
    // Log incoming request
    System.out.println("Incoming: " + request.uri());
    return next.handle(request);
})
```

**After Filter (Post-processing):**
```java
.after((request, response) -> {
    System.out.println("Response status: " + response.statusCode());
    return response;
})
```

### Using Predicates

Filter requests by headers:
```java
RouterFunctions.route()
    .GET("/greeting",
        RequestPredicates.accept(MediaType.APPLICATION_JSON),
        handler::handleGreeting)
    .build();
```

## Testing

### Run Unit Tests

```bash
mvn test
```

### Test Handler Functions

```java
@Test
void testGreetingWithName() {
    ServerRequest mockRequest = mock(ServerRequest.class);
    when(mockRequest.param("name")).thenReturn(Optional.of("Test"));

    ServerResponse response = handler.handleGreeting(mockRequest);

    assertEquals(HttpStatus.OK, response.statusCode());
}
```

## Static Resources

Access static files:
- CSS: `http://localhost:8080/css/style.css`
- JS: `http://localhost:8080/js/script.js`

### Resource Versioning

Enable cache busting with content-based versioning:
```java
@Override
public void addResourceHandlers(ResourceHandlerRegistry registry) {
    registry.addResourceHandler("/static/**")
        .addResourceLocations("classpath:/static/")
        .resourceChain(true)
        .addResolver(new VersionResourceResolver()
            .addContentVersionStrategy("/**"));
}
```

## Troubleshooting

### Common Issues

1. **Port Already in Use**
   ```
   Web server failed to start. Port 8080 was already in use.
   ```
   Solution: Change port in `application.properties` or kill the process using port 8080.

2. **Handler Not Found**
   Ensure handlers are annotated with `@Component` and are in a package scanned by Spring Boot.

3. **Route Not Matching**
   Check that the `RouterFunction` bean is properly defined and the path matches exactly.

## When to Use Functional Endpoints

**Use Functional Endpoints When:**
- Building lightweight, modular applications
- Preferring functional programming style
- Need fine-grained control over routing
- Building reactive applications (WebFlux)
- Creating testable, self-contained handlers

**Stick with Annotation-Based When:**
- Working on legacy Spring MVC projects
- Team is more comfortable with annotations
- Need rapid development with less code
- Using extensive Spring MVC features (form handling, validation, etc.)
