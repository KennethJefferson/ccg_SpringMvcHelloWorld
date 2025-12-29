package com.springmvctutorial.springbootspringmvcfirstapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class.
 *
 * This class serves as the entry point for the Spring MVC Hello World application.
 * The @SpringBootApplication annotation combines:
 * - @Configuration: Tags the class as a source of bean definitions
 * - @EnableAutoConfiguration: Tells Spring Boot to auto-configure beans
 * - @ComponentScan: Enables component scanning in this package and sub-packages
 *
 * When run, Spring Boot will:
 * 1. Start the embedded Tomcat server on port 8080
 * 2. Scan for @Controller, @Service, @Repository, and @Component classes
 * 3. Configure Thymeleaf template engine automatically
 * 4. Set up the DispatcherServlet for handling web requests
 */
@SpringBootApplication
public class SpringbootSpringmvcFirstappApplication {

	/**
	 * Main entry point for the application.
	 *
	 * @param args Command line arguments (optional)
	 */
	public static void main(String[] args) {
		SpringApplication.run(SpringbootSpringmvcFirstappApplication.class, args);
	}

}
