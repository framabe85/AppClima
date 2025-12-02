package com.appClima.weather_app_backend.controller;

import com.appClima.weather_app_backend.model.FavoriteCity;
import com.appClima.weather_app_backend.model.User;
import com.appClima.weather_app_backend.repository.FavoriteCityRepository;
import com.appClima.weather_app_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "http://localhost:4200")
public class FavoriteCityController {

    @Autowired
    private FavoriteCityRepository favoriteCityRepository;

    @Autowired
    private UserRepository userRepository;

    // 1. Guardar una ciudad favorita
    // POST /api/favorites/add
    // Esperamos un JSON así: { "userId": 1, "cityName": "Madrid" }
    @PostMapping("/add")
    public FavoriteCity addFavorite(@RequestBody Map<String, Object> payload) {

        // Extraemos los datos del JSON
        Long userId = Long.valueOf(payload.get("userId").toString());
        String cityName = payload.get("cityName").toString();

        // Buscamos al usuario en la BD para asegurarnos de que existe
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Creamos la nueva ciudad favorita y la guardamos
        FavoriteCity favorite = new FavoriteCity(cityName, user);
        return favoriteCityRepository.save(favorite);
    }

    // 2. Obtener las ciudades de un usuario
    // GET /api/favorites/user/1
    @GetMapping("/user/{userId}")
    public List<FavoriteCity> getUserFavorites(@PathVariable Long userId) {
        return favoriteCityRepository.findByUser_Id(userId);
    }
}
