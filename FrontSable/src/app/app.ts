import { Component, OnInit, inject, computed, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router'; // Remplace RouterOutlet
import { NotesSignalsComponent } from './features/notes-signals/notes-signals.component';
import { WelcomeService } from './welcome.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterModule, NotesSignalsComponent], // ✅ modules Angular valides
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App implements OnInit {
  protected title = 'frontsable';

  // Déclaré sans initialisation directe
  welcomeMessage = signal<string>(''); // valeur initiale vide

  private welcomeService = inject(WelcomeService); // ✅ méthode moderne d'injection

  ngOnInit(): void {
    this.welcomeService.fetchWelcomeMessage();

    // Synchronise le signal local avec celui du service
    this.welcomeMessage = this.welcomeService.welcomeMessage;
  }
}
