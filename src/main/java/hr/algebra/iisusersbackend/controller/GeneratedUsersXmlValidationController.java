package hr.algebra.iisusersbackend.controller;

import hr.algebra.iisusersbackend.dto.XmlValidationResult;
import hr.algebra.iisusersbackend.service.GeneratedUsersXmlValidationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GeneratedUsersXmlValidationController {

    private final GeneratedUsersXmlValidationService service;

    public GeneratedUsersXmlValidationController(GeneratedUsersXmlValidationService service) {
        this.service = service;
    }

    @GetMapping("/api/users/xml/validate")
    public XmlValidationResult validateGeneratedXml() {
        return service.validateGeneratedUsersXml();
    }
}