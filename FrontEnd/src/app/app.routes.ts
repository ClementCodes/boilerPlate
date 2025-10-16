import { Routes } from '@angular/router';
import { NotesSignalsComponent } from './features/notes-signals/notes-signals.component';
import { AuthGuard } from './shared/guards/auth.guard';

import { RegisterComponent } from './features/register/register.component';
import { Parent } from './features/learning/parent/parent';
import { LoginComponent } from './features/login/login.component';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'notes-signals', component: NotesSignalsComponent, canActivate: [AuthGuard] },
  { path: '', redirectTo: '/notes-signals', pathMatch: 'full' },
  { path: 'learning', component: Parent }, // Ajoutez cette lign
];