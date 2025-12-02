import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class AppComponent implements OnInit {
  title = 'Weather App';

  // Variables principales
  city: string = 'Madrid';
  weatherData: any = null;
  errorMessage: string = '';

  // Usuario y Login
  registerUsername: string = '';
  registerPassword: string = '';
  registerMessage: string = '';
  loginUsername: string = '';
  loginPassword: string = '';
  loginMessage: string = '';
  currentUser: any = null;

  // --- NUEVA LISTA PARA LOS FAVORITOS ---
  favorites: any[] = [];

  constructor(private http: HttpClient) {}

  ngOnInit() {
    // Al abrir la app, recuperamos al usuario si existe
    const savedUser = localStorage.getItem('weatherAppUser');
    if (savedUser) {
      this.currentUser = JSON.parse(savedUser);
      this.loadFavorites(); // ¡Y cargamos sus favoritos!
    }
  }

  // --- GESTIÓN DE TIEMPO ---
  getWeather() {
    this.http.get(`http://localhost:8080/api/weather/now?city=${this.city}`)
      .subscribe({
        next: (data: any) => this.weatherData = data,
        error: (error) => this.errorMessage = 'Error al obtener el tiempo'
      });
  }

  // --- GESTIÓN DE USUARIOS ---
  register() {
    const user = { username: this.registerUsername, password: this.registerPassword };
    this.http.post('http://localhost:8080/api/users/register', user)
      .subscribe({
        next: () => {
          this.registerMessage = '¡Registrado! Ahora inicia sesión.';
          this.registerUsername = ''; this.registerPassword = '';
        },
        error: () => this.registerMessage = 'Error al registrarse'
      });
  }

  login() {
    const user = { username: this.loginUsername, password: this.loginPassword };
    this.http.post('http://localhost:8080/api/users/login', user)
      .subscribe({
        next: (response: any) => {
          this.currentUser = response;
          this.loginMessage = '';
          localStorage.setItem('weatherAppUser', JSON.stringify(response));
          this.loadFavorites(); // ¡Cargamos favoritos al entrar!
        },
        error: () => this.loginMessage = 'Usuario o contraseña incorrectos'
      });
  }

  logout() {
    this.currentUser = null;
    this.favorites = []; // Limpiamos la lista al salir
    this.weatherData = null;
    localStorage.removeItem('weatherAppUser');
  }

  // --- NUEVAS FUNCIONES DE FAVORITOS ---

  // 1. Cargar la lista desde la base de datos
  loadFavorites() {
    if (!this.currentUser) return;
    this.http.get(`http://localhost:8080/api/favorites/user/${this.currentUser.id}`)
      .subscribe({
        next: (data: any) => {
          this.favorites = data;
          console.log("Favoritos cargados:", data);
        }
      });
  }

  // 2. Guardar la ciudad que estamos viendo
  addFavorite() {
    if (!this.currentUser || !this.weatherData) return;

    const payload = {
      userId: this.currentUser.id,
      cityName: this.weatherData.location.name // Usamos el nombre real de la API
    };

    this.http.post('http://localhost:8080/api/favorites/add', payload)
      .subscribe({
        next: () => {
          alert('¡Ciudad guardada en favoritos!');
          this.loadFavorites(); // Recargamos la lista para verla aparecer
        },
        error: () => alert('Error al guardar favorito')
      });
  }

  // 3. Clicar en un favorito para ver el tiempo
  searchFavorite(cityName: string) {
    this.city = cityName; // Ponemos el nombre en el buscador
    this.getWeather();    // Buscamos el tiempo
  }
}
