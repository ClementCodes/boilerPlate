import { Injectable, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class WelcomeService {
  private apiUrl = 'http://localhost:8081/api/welcome';

  // Signal qui contient le message de bienvenue
  private _welcomeMessage = signal<string>(''); // Valeur initiale vide

  constructor(private http: HttpClient) { }

  // Getter pour exposer le signal
  get welcomeMessage() {
    return this._welcomeMessage;
  }

  // Méthode pour déclencher la requête HTTP et mettre à jour le signal
  fetchWelcomeMessage(): void {
    this.http.get(this.apiUrl, { responseType: 'text' }).subscribe((message: string) => {
      this._welcomeMessage.set(message);
    });
  }
}
