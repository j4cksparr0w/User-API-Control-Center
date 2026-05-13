package hr.algebra.iisusersbackend.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class ApiModeController {

    @Value("${app.api.mode}")
    private String apiMode;

    @GetMapping("/api/config/mode")
    public Map<String, String> getApiMode() {
        Map<String, String> result = new LinkedHashMap<>();
        result.put("apiMode", apiMode);
        result.put("description", getDescription());
        return result;
    }

    private String getDescription() {
        if ("public".equalsIgnoreCase(apiMode)) {
            return "Public REST API mode";
        }

        return "Custom local REST API mode";
    }
}