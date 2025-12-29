package com.springmvctutorial.springbootspringmvcfirstapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Integration tests for the Spring Boot application.
 *
 * The @SpringBootTest annotation tells Spring Boot to look for a main
 * configuration class (one with @SpringBootApplication) and use that
 * to start a Spring application context.
 */
@SpringBootTest
class SpringbootSpringmvcFirstappApplicationTests {

	/**
	 * Tests that the Spring application context loads successfully.
	 * This is a smoke test that verifies the application can start.
	 */
	@Test
	void contextLoads() {
		// Test passes if the application context loads without errors
	}

}
