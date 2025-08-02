import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../shared/services/auth.service';
import { ReactiveFormsModule, FormGroup, FormBuilder, Validators, AbstractControl, ValidationErrors } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { RegisterRequest } from '../../shared/models/auth.model';

/**
 * Validateur personnalisé pour vérifier si les mots de passe correspondent.
 * @param control Le contrôle de formulaire à valider.
 * @returns Un objet d'erreur si les mots de passe ne correspondent pas, sinon null.
 */
export function passwordMatchValidator(control: AbstractControl): ValidationErrors | null {
  const password = control.get('password');
  const confirmPassword = control.get('confirmPassword');

  if (!password || !confirmPassword) {
    return null;
  }

  return password.value === confirmPassword.value ? null : { passwordMismatch: true };
}

/**
 * Composant d'enregistrement utilisateur.
 * Gère le formulaire d'enregistrement réactif et l'interaction avec le service d'authentification.
 */
@Component({
  selector: 'app-register',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './register.html',
  styleUrls: ['./register.scss']
})
export class RegisterComponent implements OnInit {

  registerForm!: FormGroup;
  isLoading = false;
  errorMessage: string | null = null;
  successMessage: string | null = null;

  constructor(private fb: FormBuilder, private authService: AuthService, private router: Router) { }

  /**
   * Initialise le formulaire d'enregistrement avec les validateurs requis et le validateur de correspondance des mots de passe.
   */
  ngOnInit(): void {
    this.registerForm = this.fb.group({
      username: ['', Validators.required],
      password: ['', [Validators.required, Validators.minLength(6)]],
      confirmPassword: ['', Validators.required]
    }, { validators: passwordMatchValidator });
  }

  /**
   * Gère la soumission du formulaire d'enregistrement.
   * Valide le formulaire, affiche les indicateurs de chargement et gère les réponses de l'API.
   */
  onSubmit(): void {
    if (this.registerForm.invalid) {
      this.registerForm.markAllAsTouched();
      return;
    }

    this.isLoading = true;
    this.errorMessage = null; // Clear previous errors
    this.successMessage = null; // Clear previous success messages

    const userInfo: RegisterRequest = {
      username: this.registerForm.value.username,
      password: this.registerForm.value.password,
      roles: ['USER'] // Default role
    };

    this.authService.register(userInfo).subscribe({
      next: () => {
        this.isLoading = false;
        this.successMessage = 'Registration successful! Redirecting to login...';
        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 2000); // Redirect after 2 seconds
      },
      error: (error: HttpErrorResponse) => {
        this.isLoading = false;
        if (error.status === 409) { // Conflict, e.g., username already exists
          this.errorMessage = 'Username already exists. Please choose a different one.';
        } else {
          this.errorMessage = 'An unexpected error occurred during registration. Please try again later.';
        }
        console.error('Registration error:', error);
      }
    });
  }
}
