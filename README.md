# Spring MVC Hello World Application

A complete Hello World web application built with Spring Boot and Spring MVC, featuring a GreetingController with Thymeleaf templating, request parameter handling, and static content serving.

## Overview

This project demonstrates the fundamentals of Spring MVC web development, including:

- **Spring Boot 3.4** - Simplified Spring application setup with auto-configuration
- **Spring MVC** - Model-View-Controller pattern for web applications
- **Thymeleaf** - Server-side Java template engine for HTML rendering
- **Request Parameter Handling** - Query string parameter binding with defaults
- **Static Content Serving** - Homepage via index.html in static resources

## Features

- **Greeting Endpoint** (`/greeting`) - Dynamic greeting with optional name parameter
- **Homepage** (`/`) - Static welcome page with link to greeting endpoint
- **Hot Reloading** - Spring Boot DevTools for instant code changes
- **Embedded Tomcat** - No external server required

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 23 | Programming Language |
| Spring Boot | 3.4.x | Application Framework |
| Spring MVC | 6.x | Web Framework |
| Spring Web | 6.x | Web Dependencies |
| Thymeleaf | 3.x | Template Engine |
| Spring Boot DevTools | 3.4.x | Development Tools |
| Maven | 3.9+ | Build Tool |
| Tomcat | 10.x (embedded) | Web Server |

## Prerequisites

- **Java 23** - [Download from Oracle](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.9+** - [Download from Apache](https://maven.apache.org/download.cgi)
- **IntelliJ IDEA** (recommended) - [Download Community Edition](https://www.jetbrains.com/idea/download/)

### Verify Java Installation

```bash
java --version
# Should output: java 23.x.x
```

## Quick Start

### 1. Clone/Download the Project

```bash
cd N:/__Java.Web.Spring/__withoutProjects/New\ Folder/CODE/__CC_Projects/Project_SpringMvcHelloWorld
```

### 2. Build the Project

```bash
./mvnw clean install
# or if Maven is installed globally:
mvn clean install
```

### 3. Run the Application

```bash
./mvnw spring-boot:run
# or
mvn spring-boot:run
```

### 4. Access the Application

- **Homepage**: http://localhost:8080
- **Greeting (default)**: http://localhost:8080/greeting
- **Greeting (custom name)**: http://localhost:8080/greeting?name=YourName

## Project Structure

```
Project_SpringMvcHelloWorld/
├── pom.xml                              # Maven build configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/springmvctutorial/springbootspringmvcfirstapp/
│   │   │       ├── SpringbootSpringmvcFirstappApplication.java  # Main class
│   │   │       └── GreetingController.java                      # Web controller
│   │   └── resources/
│   │       ├── application.properties   # Application configuration
│   │       ├── static/
│   │       │   └── index.html           # Homepage (static)
│   │       └── templates/
│   │           └── greeting.html        # Greeting page (Thymeleaf)
│   └── test/
│       └── java/
│           └── com/springmvctutorial/springbootspringmvcfirstapp/
│               └── SpringbootSpringmvcFirstappApplicationTests.java
├── README.md
├── USAGE.md
├── CHANGELOG.md
└── CLAUDE.md
```

## How It Works

### MVC Architecture

1. **Model** - The `name` attribute passed to the view via Spring's `Model` object
2. **View** - Thymeleaf templates (`greeting.html`) that render dynamic HTML
3. **Controller** - `GreetingController` handles HTTP requests and coordinates model/view

### Request Flow

```
Browser Request → DispatcherServlet → GreetingController → Model → Thymeleaf → HTML Response
```

### Key Components

#### GreetingController.java
- `@Controller` annotation marks it as a Spring MVC controller
- `@GetMapping("/greeting")` maps HTTP GET requests to the greeting endpoint
- `@RequestParam` binds query parameters with optional defaults

#### greeting.html (Thymeleaf)
- Uses `th:text` to dynamically insert the name variable
- Expression syntax: `${name}` accesses model attributes

#### index.html (Static)
- Served automatically as the welcome page
- Located in `src/main/resources/static/`

## Development

### Enable Hot Reloading in IntelliJ

1. Go to **Settings** → **Build, Execution, Deployment** → **Compiler**
2. Check **Build project automatically**
3. Press `Ctrl+Shift+A`, search for "Registry"
4. Enable `compiler.automake.allow.when.app.running`

### DevTools Features

- **Hot Swapping** - Java code changes apply without full restart
- **Template Caching Disabled** - See template changes immediately
- **LiveReload** - Browser auto-refreshes on changes

## Running from Command Line

### Using Maven Wrapper (Recommended)

```bash
# Build
./mvnw clean package

# Run
java -jar target/springboot-springmvc-firstapp-0.0.1-SNAPSHOT.jar
```

### Using Global Maven

```bash
# Build
mvn clean package

# Run
mvn spring-boot:run
```

## Configuration

### application.properties

```properties
# Server port (default: 8080)
server.port=8080

# Thymeleaf cache (disable for development)
spring.thymeleaf.cache=false
```

## API Reference

### GET /greeting

Returns a greeting page with a personalized message.

**Parameters:**
| Parameter | Type | Required | Default | Description |
|-----------|------|----------|---------|-------------|
| name | String | No | "World" | Name to greet |

**Example Requests:**
```
GET /greeting              → "Hello, World!"
GET /greeting?name=User    → "Hello, User!"
GET /greeting?name=Spring  → "Hello, Spring!"
```

## Learning Outcomes

After completing this project, you will understand:

1. ✅ How Spring Boot simplifies Spring MVC setup
2. ✅ The Model-View-Controller pattern in web applications
3. ✅ Creating controllers with `@Controller` and `@GetMapping`
4. ✅ Request parameter binding with `@RequestParam`
5. ✅ Thymeleaf template syntax and data binding
6. ✅ Static vs dynamic content serving in Spring Boot
7. ✅ Spring Boot DevTools for development efficiency

## Next Steps

After mastering this Hello World application, consider building:

- **Blog Application** - CRUD operations, database integration
- **To-Do List Application** - Form handling, validation, persistence
- **REST API** - `@RestController`, JSON responses, HTTP methods

## Resources

- [Spring MVC Documentation](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)
- [Spring Initializr](https://start.spring.io/)

## License

This project is for educational purposes as part of the Spring MVC course curriculum.
