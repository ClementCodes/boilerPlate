import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class WelcomeService {
  private apiUrl = 'http://localhost:8081/api/welcome'; // URL de votre backend

  constructor(private http: HttpClient) { }

  getWelcomeMessage(): Observable<string> {
    return this.http.get(this.apiUrl, { responseType: 'text' });
  }
}