package com.appClima.weather_app_backend.controller;

import com.appClima.weather_app_backend.model.User;
import com.appClima.weather_app_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; // <-- IMPORTANTE
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User registerUser(@RequestBody User newUser) {
        return userRepository.save(newUser);
    }

    // --- NUEVO ENDPOINT DE LOGIN ---
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User loginData) {
        // 1. Buscamos al usuario por su nombre
        User foundUser = userRepository.findByUsername(loginData.getUsername());

        // 2. Comprobamos si existe Y si la contraseña coincide
        if (foundUser != null && foundUser.getPassword().equals(loginData.getPassword())) {
            // ¡Éxito! Devolvemos el usuario encontrado
            return ResponseEntity.ok(foundUser);
        } else {
            // ¡Error! Devolvemos un error 401 (No autorizado)
            return ResponseEntity.status(401).body("Usuario o contraseña incorrectos");
        }
    }

    @GetMapping
    public Iterable<User> getAllUsers() {
        return userRepository.findAll();
    }
}