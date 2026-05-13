package hr.algebra.iisusersbackend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/users-page")
    public String usersPage() {
        return "users";
    }

    @GetMapping("/soap-page")
    public String soapPage() {
        return "soap";
    }

    @GetMapping("/weather-page")
    public String weatherPage() {
        return "weather";
    }

    @GetMapping("/xml-validation-page")
    public String xmlValidationPage() {
        return "xml-validation";
    }

    @GetMapping("/import-page")
    public String importPage() {
        return "import";
    }

    @GetMapping("/graphql-page")
    public String graphqlPage() {
        return "graphql";
    }
}