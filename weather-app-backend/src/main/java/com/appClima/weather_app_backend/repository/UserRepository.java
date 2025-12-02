package com.appClima.weather_app_backend.repository;

import com.appClima.weather_app_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // ¡NUEVO PODER! ⚡
    // Solo con escribir esto, Spring crea el código SQL para buscar por la columna "username".
    User findByUsername(String username);
}