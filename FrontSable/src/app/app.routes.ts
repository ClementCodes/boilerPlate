import { Routes } from '@angular/router';
import { NotesSignalsComponent } from './features/notes-signals/notes-signals.component';
import { AuthGuard } from './shared/guards/auth.guard';
import { LoginComponent } from './features/login/login';
import { RegisterComponent } from './features/register/register';
import { Parent } from './features/learning/parent/parent';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'notes-signals', component: NotesSignalsComponent, canActivate: [AuthGuard] },
  { path: '', redirectTo: '/notes-signals', pathMatch: 'full' },
  { path: 'learning', component: Parent }, // Ajoutez cette lign
];