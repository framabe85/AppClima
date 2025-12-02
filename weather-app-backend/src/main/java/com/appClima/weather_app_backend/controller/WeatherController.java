package com.appClima.weather_app_backend.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.CrossOrigin; // <-- IMPORTANTE

@RestController
@RequestMapping("/api/weather")
// ¡MAGIA AQUÍ ABAJO! 👇
// Esto le dice a Java: "Deja pasar a las peticiones que vengan de localhost:4200"
@CrossOrigin(origins = "http://localhost:4200")
public class WeatherController {

    @Value("${weatherapi.api.key}")
    private String apiKey;

    @GetMapping("/hello")
    public String sayHello() {
        return "¡Hola! Tu backend de Java está funcionando correctamente. 🚀";
    }

    @GetMapping("/now")
    public String getCurrentWeather(@RequestParam String city) {
        RestTemplate restTemplate = new RestTemplate();
        String apiUrl = String.format(
                "http://api.weatherapi.com/v1/current.json?key=%s&q=%s&lang=es",
                apiKey,
                city
        );

        try {
            return restTemplate.getForObject(apiUrl, String.class);
        } catch (HttpClientErrorException e) {
            return String.format(
                    "{\"error\": \"Error al obtener datos de WeatherAPI: %s\", \"description\": \"%s\"}",
                    e.getStatusCode().toString(),
                    e.getResponseBodyAsString()
            );
        }
    }
}