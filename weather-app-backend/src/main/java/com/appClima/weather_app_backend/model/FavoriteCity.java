package com.appClima.weather_app_backend.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore; // Importante para evitar bucles infinitos

@Entity
@Table(name = "favorite_cities")
public class FavoriteCity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cityName;


    // @ManyToOne: Muchas ciudades pueden pertenecer a Un usuario.
    // @JoinColumn: Crea una columna "user_id" en la base de datos para saber de quién es.
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    // @JsonIgnore: Cuando pidamos la ciudad, no nos devuelvas al usuario completo otra vez (evita errores).
    @JsonIgnore
    private User user;

    public FavoriteCity() {
    }

    public FavoriteCity(String cityName, User user) {
        this.cityName = cityName;
        this.user = user;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
