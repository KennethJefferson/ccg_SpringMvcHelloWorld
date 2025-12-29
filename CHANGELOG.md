# Changelog

All notable changes to the Spring MVC Hello World project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2024-12-29

### Added

- **Initial Release** - Complete Spring MVC Hello World application

#### Core Features
- `GreetingController` with `@GetMapping("/greeting")` endpoint
- Request parameter handling with `@RequestParam` annotation
- Default value "World" when no name parameter provided
- Query string parameter support (`?name=User`)

#### Templates
- `greeting.html` - Thymeleaf template for dynamic greeting display
- `index.html` - Static homepage with link to greeting endpoint

#### Configuration
- `pom.xml` - Maven build configuration with all dependencies
- `application.properties` - Server and Thymeleaf configuration
- Spring Boot 3.4 with Java 23 support

#### Dependencies
- Spring Boot Starter Web 3.4.x
- Spring Boot Starter Thymeleaf 3.4.x
- Spring Boot DevTools 3.4.x

#### Documentation
- `README.md` - Project overview and quick start guide
- `USAGE.md` - Detailed usage instructions and examples
- `CHANGELOG.md` - Version history (this file)
- `CLAUDE.md` - AI assistant instructions

### Technical Details

- **Java Version**: 23
- **Spring Boot Version**: 3.4.1
- **Build Tool**: Maven
- **Packaging**: JAR
- **Embedded Server**: Tomcat 10.x
- **Template Engine**: Thymeleaf 3.x

---

## Development Notes

### What Was Implemented

This project follows the "Serving Web Content with Spring MVC" tutorial, implementing:

1. **Project Setup via Spring Initializr**
   - Maven project with Java 23
   - Spring Web, Thymeleaf, and DevTools dependencies

2. **Web Controller Creation**
   - `@Controller` annotated class
   - GET mapping for `/greeting` endpoint
   - Request parameter binding with defaults

3. **Thymeleaf Template**
   - Dynamic content rendering
   - Model attribute access with `${name}`

4. **Static Homepage**
   - `index.html` in static resources
   - Automatic welcome page serving

5. **Spring Boot DevTools Integration**
   - Hot swapping support
   - Template caching disabled for development
   - LiveReload compatibility

### Architecture Decisions

| Decision | Rationale |
|----------|-----------|
| Standalone JAR | Embedded Tomcat for easy deployment |
| Thymeleaf | Server-side templating recommended by Spring |
| Maven | Standard build tool with wide IDE support |
| Java 23 | Latest stable version supported by Spring Boot 3.4 |

---

## Future Enhancements

Potential improvements for future versions:

- [ ] Add form submission handling
- [ ] Implement POST endpoint
- [ ] Add CSS styling
- [ ] Include validation annotations
- [ ] Add unit tests for controller
- [ ] Add integration tests
- [ ] Implement error handling pages
- [ ] Add multiple language support (i18n)
