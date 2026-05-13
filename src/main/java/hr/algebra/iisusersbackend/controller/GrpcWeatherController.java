package hr.algebra.iisusersbackend.controller;

import hr.algebra.iisusersbackend.grpc.WeatherResponse;
import hr.algebra.iisusersbackend.service.GrpcWeatherClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
public class GrpcWeatherController {

    private final GrpcWeatherClientService grpcWeatherClientService;

    public GrpcWeatherController(GrpcWeatherClientService grpcWeatherClientService) {
        this.grpcWeatherClientService = grpcWeatherClientService;
    }

    @GetMapping("/api/weather/grpc/{city}")
    public Map<String, Object> getTemperature(@PathVariable String city) {
        WeatherResponse response = grpcWeatherClientService.getTemperature(city);

        List<Map<String, String>> items = new ArrayList<>();

        response.getItemsList().forEach(item -> {
            Map<String, String> map = new LinkedHashMap<>();
            map.put("city", item.getCity());
            map.put("temperature", item.getTemperature());
            items.add(map);
        });

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", response.getMessage());
        body.put("items", items);

        return body;
    }
}