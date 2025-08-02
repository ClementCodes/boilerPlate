import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';
import { LoginRequest, LoginResponse, RegisterRequest, RegisterResponse } from '../models/auth.model';

/**
 * Service de gestion de l'authentification des utilisateurs.
 * Permet la connexion, l'inscription, la déconnexion et la gestion des tokens JWT.
 */
@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiUrl = 'http://localhost:8081/api/v1/auth';

  constructor(private http: HttpClient) { }

  /**
   * Tente de connecter un utilisateur avec les identifiants fournis.
   * En cas de succès, stocke le token JWT dans le localStorage.
   * @param credentials Les identifiants de connexion (nom d'utilisateur et mot de passe).
   * @returns Un Observable de la réponse de connexion.
   */
  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/authenticate`, credentials).pipe(
      tap((response: LoginResponse) => {
        localStorage.setItem('access_token', response.access_token);
      })
    );
  }

  /**
   * Tente d'enregistrer un nouvel utilisateur avec les informations fournies.
   * En cas de succès, stocke le token JWT dans le localStorage.
   * @param userInfo Les informations d'enregistrement de l'utilisateur (nom d'utilisateur, mot de passe, rôles).
   * @returns Un Observable de la réponse d'enregistrement.
   */
  register(userInfo: RegisterRequest): Observable<RegisterResponse> {
    return this.http.post<RegisterResponse>(`${this.apiUrl}/register`, userInfo).pipe(
      tap((response: RegisterResponse) => {
        localStorage.setItem('access_token', response.access_token);
      })
    );
  }

  /**
   * Déconnecte l'utilisateur en supprimant le token JWT du localStorage.
   */
  logout(): void {
    localStorage.removeItem('access_token');
  }

  /**
   * Vérifie si un utilisateur est actuellement connecté en vérifiant la présence du token JWT.
   * @returns true si un token est présent, false sinon.
   */
  isLoggedIn(): boolean {
    return !!localStorage.getItem('access_token');
  }

  /**
   * Récupère le token JWT stocké dans le localStorage.
   * @returns Le token JWT ou null s'il n'est pas présent.
   */
  getToken(): string | null {
    return localStorage.getItem('access_token');
  }
}
