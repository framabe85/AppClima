package com.appClima.weather_app_backend.repository;

import com.appClima.weather_app_backend.model.FavoriteCity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FavoriteCityRepository extends JpaRepository<FavoriteCity, Long> {

    // Método para buscar: Spring entiende que queremos buscar por el campo "id" dentro del objeto "user".
    // SQL equivalente: SELECT * FROM favorite_cities WHERE user_id = ?
    List<FavoriteCity> findByUser_Id(Long userId);
}
