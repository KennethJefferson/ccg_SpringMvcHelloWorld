# Usage Guide - Spring MVC Hello World

This guide provides detailed instructions for running, testing, and extending the Spring MVC Hello World application.

## Table of Contents

1. [Running the Application](#running-the-application)
2. [Testing the Endpoints](#testing-the-endpoints)
3. [Understanding the Code](#understanding-the-code)
4. [Customization Examples](#customization-examples)
5. [Development Workflow](#development-workflow)
6. [Troubleshooting](#troubleshooting)

---

## Running the Application

### Option 1: Using IntelliJ IDEA (Recommended)

1. **Open the Project**
   - File → Open → Navigate to `Project_SpringMvcHelloWorld`
   - Select the `pom.xml` file and click "Open as Project"

2. **Wait for Dependencies**
   - IntelliJ will automatically download Maven dependencies
   - Watch the progress bar in the bottom right

3. **Run the Application**
   - Navigate to `SpringbootSpringmvcFirstappApplication.java`
   - Right-click → Run 'SpringbootSpringmvc...main()'
   - Or click the green play button next to `main()`

4. **Verify Startup**
   - Look for the Spring ASCII art banner in the console
   - Confirm: `Tomcat started on port(s): 8080`

### Option 2: Using Maven Command Line

```bash
# Navigate to project directory
cd "N:/__Java.Web.Spring/__withoutProjects/New Folder/CODE/__CC_Projects/Project_SpringMvcHelloWorld"

# Run with Maven wrapper
./mvnw spring-boot:run

# Or with global Maven installation
mvn spring-boot:run
```

### Option 3: Running the JAR File

```bash
# Build the JAR
./mvnw clean package

# Run the JAR
java -jar target/springboot-springmvc-firstapp-0.0.1-SNAPSHOT.jar
```

---

## Testing the Endpoints

### Homepage (Static Content)

**URL:** `http://localhost:8080`

**Expected Result:**
```
Get your greeting here
```

This page is served from `src/main/resources/static/index.html`.

### Greeting Endpoint (Default)

**URL:** `http://localhost:8080/greeting`

**Expected Result:**
```
Hello, World!
```

When no `name` parameter is provided, the default value "World" is used.

### Greeting Endpoint (Custom Name)

**URL:** `http://localhost:8080/greeting?name=User`

**Expected Result:**
```
Hello, User!
```

The `name` query parameter overrides the default value.

### Testing with cURL

```bash
# Default greeting
curl http://localhost:8080/greeting

# Custom greeting
curl "http://localhost:8080/greeting?name=Developer"

# Homepage
curl http://localhost:8080
```

### Testing with Browser Developer Tools

1. Open browser DevTools (F12)
2. Go to Network tab
3. Navigate to `http://localhost:8080/greeting?name=Test`
4. Inspect the request:
   - Method: GET
   - Status: 200 OK
   - Content-Type: text/html

---

## Understanding the Code

### GreetingController.java

```java
@Controller  // Marks this class as a Spring MVC controller
public class GreetingController {

    @GetMapping("/greeting")  // Maps GET requests to /greeting
    public String greeting(
        @RequestParam(name="name", required=false, defaultValue="World") String name,
        Model model) {

        model.addAttribute("name", name);  // Add name to model
        return "greeting";  // Return view name (greeting.html)
    }
}
```

**Key Concepts:**

| Annotation | Purpose |
|------------|---------|
| `@Controller` | Marks class as web controller (returns views) |
| `@GetMapping` | Maps HTTP GET requests to handler method |
| `@RequestParam` | Binds query parameter to method argument |

**@RequestParam Options:**
- `name` - Parameter name in the URL
- `required` - Whether parameter is mandatory (default: true)
- `defaultValue` - Value to use if parameter is absent

### greeting.html (Thymeleaf Template)

```html
<!DOCTYPE HTML>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Getting Started: Serving Web Content</title>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
</head>
<body>
    <p th:text="'Hello, ' + ${name} + '!'"/>
</body>
</html>
```

**Thymeleaf Syntax:**
- `xmlns:th` - Declares Thymeleaf namespace
- `th:text` - Sets element text content
- `${name}` - Expression to access model attribute

### index.html (Static Homepage)

```html
<!DOCTYPE HTML>
<html>
<head>
    <title>Getting Started: Serving Web Content</title>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
</head>
<body>
    <p>Get your greeting <a href="/greeting">here</a></p>
</body>
</html>
```

This file is served as static content without any server-side processing.

---

## Customization Examples

### Adding a New Endpoint

Create a new method in `GreetingController.java`:

```java
@GetMapping("/farewell")
public String farewell(
    @RequestParam(name="name", required=false, defaultValue="Friend") String name,
    Model model) {

    model.addAttribute("name", name);
    return "farewell";
}
```

Create `src/main/resources/templates/farewell.html`:

```html
<!DOCTYPE HTML>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Farewell</title>
</head>
<body>
    <p th:text="'Goodbye, ' + ${name} + '! See you soon!'"/>
</body>
</html>
```

### Adding Multiple Parameters

```java
@GetMapping("/personalized-greeting")
public String personalizedGreeting(
    @RequestParam(name="firstName", defaultValue="John") String firstName,
    @RequestParam(name="lastName", defaultValue="Doe") String lastName,
    @RequestParam(name="title", defaultValue="Mr.") String title,
    Model model) {

    model.addAttribute("firstName", firstName);
    model.addAttribute("lastName", lastName);
    model.addAttribute("title", title);
    return "personalized-greeting";
}
```

**Access:** `http://localhost:8080/personalized-greeting?firstName=Jane&lastName=Smith&title=Ms.`

### Adding CSS Styling

Create `src/main/resources/static/css/style.css`:

```css
body {
    font-family: Arial, sans-serif;
    max-width: 800px;
    margin: 50px auto;
    padding: 20px;
    background-color: #f5f5f5;
}

h1 {
    color: #6db33f; /* Spring Green */
}

a {
    color: #6db33f;
    text-decoration: none;
}
```

Reference in HTML:

```html
<link rel="stylesheet" href="/css/style.css">
```

---

## Development Workflow

### 1. Enable DevTools Hot Reload

DevTools is already included in the project. For full hot-reload in IntelliJ:

1. Go to **Settings** → **Build, Execution, Deployment** → **Compiler**
2. Enable **Build project automatically**
3. Go to **Settings** → **Advanced Settings**
4. Enable **Allow auto-make to start even if developed application is currently running**

### 2. Making Changes

1. **Java Code Changes**: Save the file, application auto-restarts
2. **Template Changes**: Save the file, refresh browser (no restart needed)
3. **Static Resource Changes**: Save the file, refresh browser

### 3. Debugging

1. Set breakpoints in controller methods
2. Run in Debug mode (Shift+F9)
3. Make a request to trigger the breakpoint
4. Inspect variables in the debugger

### 4. Viewing Logs

Application logs appear in the console. Add more logging:

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class GreetingController {

    private static final Logger logger = LoggerFactory.getLogger(GreetingController.class);

    @GetMapping("/greeting")
    public String greeting(@RequestParam(name="name", required=false, defaultValue="World") String name, Model model) {
        logger.info("Greeting requested for name: {}", name);
        model.addAttribute("name", name);
        return "greeting";
    }
}
```

---

## Troubleshooting

### Issue: Application Won't Start

**Symptom:** `Application failed to start` or port binding error

**Solutions:**
1. Check if port 8080 is in use:
   ```bash
   netstat -an | findstr 8080  # Windows
   lsof -i :8080               # Mac/Linux
   ```
2. Change port in `application.properties`:
   ```properties
   server.port=8081
   ```

### Issue: Whitelabel Error Page

**Symptom:** "Whitelabel Error Page" when accessing an endpoint

**Possible Causes:**
1. Template file missing or misnamed
2. Controller method returning wrong view name
3. Thymeleaf syntax error in template

**Solutions:**
1. Verify template exists: `src/main/resources/templates/greeting.html`
2. Check controller `return` statement matches template name (without `.html`)
3. Check Thymeleaf syntax in template

### Issue: 404 Not Found for Static Resources

**Symptom:** CSS/JS/images not loading

**Solutions:**
1. Verify files are in `src/main/resources/static/`
2. Reference with leading slash: `/css/style.css`
3. Clear browser cache and refresh

### Issue: Changes Not Reflecting

**Symptom:** Code changes not visible after save

**Solutions:**
1. Verify DevTools is enabled (check console for restart messages)
2. Rebuild project: Build → Rebuild Project
3. Stop and restart the application

### Issue: Java Version Mismatch

**Symptom:** `Unsupported class file major version` error

**Solutions:**
1. Verify Java 23 is installed: `java --version`
2. Set Project SDK in IntelliJ:
   - File → Project Structure → Project → SDK
   - Select Java 23
3. Update `pom.xml` if using different Java version:
   ```xml
   <properties>
       <java.version>23</java.version>
   </properties>
   ```

### Issue: Maven Dependencies Not Downloading

**Symptom:** Import errors, unresolved dependencies

**Solutions:**
1. Reimport Maven project:
   - Right-click `pom.xml` → Maven → Reimport
2. Clear Maven cache:
   ```bash
   rm -rf ~/.m2/repository
   ./mvnw clean install
   ```
3. Check internet connection and proxy settings

---

## Quick Reference

| Action | Command/Location |
|--------|------------------|
| Run Application | `./mvnw spring-boot:run` |
| Build JAR | `./mvnw clean package` |
| Homepage | `http://localhost:8080` |
| Greeting | `http://localhost:8080/greeting` |
| Custom Greeting | `http://localhost:8080/greeting?name=YourName` |
| Main Class | `SpringbootSpringmvcFirstappApplication.java` |
| Controller | `GreetingController.java` |
| Templates | `src/main/resources/templates/` |
| Static Files | `src/main/resources/static/` |
| Configuration | `src/main/resources/application.properties` |
