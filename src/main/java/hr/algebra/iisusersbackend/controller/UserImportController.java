package hr.algebra.iisusersbackend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import hr.algebra.iisusersbackend.model.AppUser;
import hr.algebra.iisusersbackend.repository.AppUserRepository;
import hr.algebra.iisusersbackend.service.UserImportValidationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users/import")
public class UserImportController {

    private final AppUserRepository repository;
    private final UserImportValidationService validationService;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final XmlMapper xmlMapper = new XmlMapper();

    public UserImportController(AppUserRepository repository, UserImportValidationService validationService) {
        this.repository = repository;
        this.validationService = validationService;
    }

    @PostMapping(value = "/json", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> importJson(@RequestBody String json) {
        List<String> errors = validationService.validateJson(json);

        if (!errors.isEmpty()) {
            return validationResponse("JSON validation failed", errors);
        }

        try {
            AppUser user = objectMapper.readValue(json, AppUser.class);
            user.setId(null);
            AppUser savedUser = repository.save(user);
            return ResponseEntity.ok(savedUser);
        } catch (Exception ex) {
            return validationResponse("JSON could not be saved", List.of(ex.getMessage()));
        }
    }

    @PostMapping(value = "/xml", consumes = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<?> importXml(@RequestBody String xml) {
        List<String> errors = validationService.validateXml(xml);

        if (!errors.isEmpty()) {
            return validationResponse("XML validation failed", errors);
        }

        try {
            AppUser user = xmlMapper.readValue(xml, AppUser.class);
            user.setId(null);
            AppUser savedUser = repository.save(user);
            return ResponseEntity.ok(savedUser);
        } catch (Exception ex) {
            return validationResponse("XML could not be saved", List.of(ex.getMessage()));
        }
    }

    private ResponseEntity<Map<String, Object>> validationResponse(String message, List<String> errors) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", 400);
        body.put("message", message);
        body.put("errors", errors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}