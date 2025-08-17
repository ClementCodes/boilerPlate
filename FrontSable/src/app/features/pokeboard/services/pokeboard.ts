import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable, throwError, timeout, retry, timer, catchError, tap } from 'rxjs';
import { Tableau } from '../../../shared/models/pokeboard.model';
import { environment } from '../../../../environments/environment';


@Injectable({
  providedIn: 'root'
})
export class PokeboardService {
  private readonly apiUrl: string;
  private readonly http = inject(HttpClient);

  constructor() {
    // Configuration via environment ou injection token
    this.apiUrl = environment.apiBaseUrl + '/api/v1/pokeboard/tableaux';
  }

  /**
   * Récupère un tableau complet par son identifiant.
   * @param id L'identifiant du tableau à récupérer.
   * @returns Un Observable contenant les données du tableau.
   */
  getTableauById(id: number): Observable<Tableau> {
    if (!id || id <= 0) {
      return throwError(() => new Error('ID invalide'));
    }

    const url = `${this.apiUrl}/${id}`;

    return this.http.get<Tableau>(url).pipe(
      timeout(10000), // Timeout de 10 secondes
      retry({
        count: 2,
        delay: (error, retryCount) => timer(retryCount * 1000)
      }),
      catchError(this.handleError.bind(this)),
      tap(tableau => console.log(`Tableau récupéré:`, tableau.id))
    );
  }

  /**
   * Gestion centralisée des erreurs HTTP
   */
  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'Une erreur inattendue s\'est produite';

    if (error.error instanceof ErrorEvent) {
      // Erreur côté client
      errorMessage = `Erreur client: ${error.error.message}`;
    } else {
      // Erreur côté serveur
      switch (error.status) {
        case 404:
          errorMessage = 'Tableau non trouvé';
          break;
        case 400:
          errorMessage = 'Requête invalide';
          break;
        case 500:
          errorMessage = 'Erreur serveur interne';
          break;
        default:
          errorMessage = `Erreur ${error.status}: ${error.message}`;
      }
    }

    console.error('Erreur dans PokeboardService:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
