# CLAUDE.md - AI Assistant Instructions

This file provides context and instructions for AI assistants working on this Spring MVC Hello World project.

## Project Overview

This is a beginner-level Spring MVC web application demonstrating:
- Spring Boot 3.4 with Java 23
- Spring MVC controller pattern
- Thymeleaf template engine
- Request parameter handling
- Static content serving

## Tech Stack

- **Language**: Java 23
- **Framework**: Spring Boot 3.4.x, Spring MVC
- **Template Engine**: Thymeleaf 3.x
- **Build Tool**: Maven
- **Server**: Embedded Tomcat

## Project Structure

```
Project_SpringMvcHelloWorld/
├── pom.xml                              # Maven configuration
├── src/main/java/com/springmvctutorial/springbootspringmvcfirstapp/
│   ├── SpringbootSpringmvcFirstappApplication.java  # Main entry point
│   └── GreetingController.java                      # Web controller
├── src/main/resources/
│   ├── application.properties           # App configuration
│   ├── static/
│   │   └── index.html                   # Homepage (static)
│   └── templates/
│       └── greeting.html                # Greeting template (Thymeleaf)
└── src/test/java/.../
    └── SpringbootSpringmvcFirstappApplicationTests.java
```

## Key Files and Their Purpose

### SpringbootSpringmvcFirstappApplication.java
- Main entry point with `@SpringBootApplication`
- Contains `main()` method that starts Spring Boot
- Auto-configures the application

### GreetingController.java
- `@Controller` annotated class
- Handles `/greeting` endpoint via `@GetMapping`
- Uses `@RequestParam` for query parameter binding
- Default value "World" when name not provided
- Returns view name "greeting" (maps to greeting.html)

### greeting.html
- Thymeleaf template in `templates/` directory
- Uses `th:text` for dynamic content
- Accesses model attribute via `${name}`

### index.html
- Static HTML in `static/` directory
- Automatically served as welcome page at root URL
- Contains link to `/greeting` endpoint

## Common Tasks

### Running the Application
```bash
./mvnw spring-boot:run
# or
mvn spring-boot:run
```

### Building the JAR
```bash
./mvnw clean package
java -jar target/springboot-springmvc-firstapp-0.0.1-SNAPSHOT.jar
```

### Testing Endpoints
- Homepage: `http://localhost:8080`
- Default greeting: `http://localhost:8080/greeting`
- Custom greeting: `http://localhost:8080/greeting?name=User`

## Development Guidelines

### Adding New Endpoints

1. Add method to `GreetingController` or create new controller
2. Use appropriate mapping annotation (`@GetMapping`, `@PostMapping`, etc.)
3. Create corresponding template in `templates/` directory
4. Return the view name (without `.html` extension)

### Example New Endpoint

```java
@GetMapping("/welcome")
public String welcome(@RequestParam(defaultValue="Guest") String visitor, Model model) {
    model.addAttribute("visitor", visitor);
    return "welcome";
}
```

### Adding Static Resources

Place files in `src/main/resources/static/`:
- CSS: `static/css/style.css` → access via `/css/style.css`
- JS: `static/js/app.js` → access via `/js/app.js`
- Images: `static/images/logo.png` → access via `/images/logo.png`

## Spring MVC Concepts Used

| Concept | Annotation/Class | Purpose |
|---------|------------------|---------|
| Controller | `@Controller` | Marks class as web controller |
| Request Mapping | `@GetMapping` | Maps HTTP GET to method |
| Request Parameter | `@RequestParam` | Binds query params to args |
| Model | `Model` interface | Passes data to view |
| View Resolution | Return `String` | Template name to render |

## Thymeleaf Syntax Reference

| Syntax | Purpose | Example |
|--------|---------|---------|
| `th:text` | Set element text | `th:text="${name}"` |
| `th:href` | Dynamic URL | `th:href="@{/greeting}"` |
| `th:if` | Conditional | `th:if="${condition}"` |
| `th:each` | Iteration | `th:each="item : ${items}"` |
| `${}` | Variable expression | `${model.attribute}` |
| `@{}` | URL expression | `@{/path}` |

## Important Notes

1. **Template Location**: Thymeleaf templates MUST be in `src/main/resources/templates/`
2. **Static Location**: Static files MUST be in `src/main/resources/static/`
3. **View Names**: Controller returns view name without `.html` extension
4. **DevTools**: Auto-restart is enabled - save files to trigger reload
5. **Port**: Default port is 8080, configurable in `application.properties`

## Troubleshooting

### Common Issues

1. **Whitelabel Error Page**
   - Check template file exists and name matches return value
   - Verify Thymeleaf syntax is correct

2. **404 Not Found**
   - Verify endpoint URL matches `@GetMapping` value
   - Check static file location

3. **Port Already in Use**
   - Change `server.port` in `application.properties`
   - Kill existing process on port 8080

### Useful Commands

```bash
# Check Java version
java --version

# Clean build
./mvnw clean

# Skip tests
./mvnw package -DskipTests

# Run with debug logging
./mvnw spring-boot:run -Dspring-boot.run.arguments="--debug"
```

## Related Documentation

- [Spring Boot Docs](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring MVC Docs](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Thymeleaf Docs](https://www.thymeleaf.org/documentation.html)
- [Maven Wrapper](https://maven.apache.org/wrapper/)
