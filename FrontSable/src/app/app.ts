import { Component, OnInit, ChangeDetectorRef } from '@angular/core'; // Nouveau : Importation de ChangeDetectorRef
import { RouterOutlet } from '@angular/router';
import { WelcomeService } from './welcome.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App implements OnInit {
  protected title = 'frontsable';
  welcomeMessage: string = '';

  constructor(
    private welcomeService: WelcomeService,
    private cdr: ChangeDetectorRef // Nouveau : Injection de ChangeDetectorRef
  ) { }

  ngOnInit(): void {
    this.welcomeService.getWelcomeMessage().subscribe(message => {
      this.welcomeMessage = message;
      this.cdr.detectChanges(); // Nouveau : Déclenche manuellement la détection des changements
    });
  }
}
