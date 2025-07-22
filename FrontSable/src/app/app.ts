import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { NotesSignalsComponent } from './features/notes-signals/notes-signals.component';
import { TranslateModule, TranslateService } from '@ngx-translate/core';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterModule, NotesSignalsComponent, TranslateModule],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App implements OnInit {
  private translate = inject(TranslateService);

  constructor() {
    this.translate.setDefaultLang('fr-FR');
    this.translate.use('fr-FR');
  }

  ngOnInit(): void { }
}
