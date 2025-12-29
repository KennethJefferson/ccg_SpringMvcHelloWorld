package com.springmvctutorial.springbootspringmvcfirstapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Web controller for handling greeting requests.
 *
 * This controller demonstrates the core concepts of Spring MVC:
 * - @Controller annotation marks this class as a Spring MVC controller
 * - @GetMapping maps HTTP GET requests to handler methods
 * - @RequestParam binds query string parameters to method arguments
 * - Model object passes data from controller to view
 *
 * The greeting endpoint is accessible at: http://localhost:8080/greeting
 * Optional query parameter: ?name=YourName (defaults to "World")
 */
@Controller
public class GreetingController {

    /**
     * Handles GET requests to the /greeting endpoint.
     *
     * This method demonstrates:
     * 1. @GetMapping annotation ensures HTTP GET requests to /greeting are handled here
     * 2. @RequestParam binds the "name" query parameter to the name variable
     *    - name="name": the parameter name in the URL query string
     *    - required=false: the parameter is optional
     *    - defaultValue="World": used when parameter is absent
     * 3. Model object holds attributes to be rendered by the view
     * 4. Return value "greeting" maps to templates/greeting.html via Thymeleaf
     *
     * Example URLs:
     * - http://localhost:8080/greeting → "Hello, World!"
     * - http://localhost:8080/greeting?name=User → "Hello, User!"
     *
     * @param name The name to greet (optional, defaults to "World")
     * @param model The Spring Model object to pass data to the view
     * @return The name of the view template to render (greeting.html)
     */
    @GetMapping("/greeting")
    public String greeting(
            @RequestParam(name = "name", required = false, defaultValue = "World") String name,
            Model model) {

        // Add the name attribute to the model
        // This will be accessible in the Thymeleaf template as ${name}
        model.addAttribute("name", name);

        // Return the view name (Thymeleaf will look for templates/greeting.html)
        return "greeting";
    }
}
