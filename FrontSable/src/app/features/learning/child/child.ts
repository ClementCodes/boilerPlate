import { Component, input, output } from '@angular/core';

@Component({
  selector: 'app-child',
  imports: [],
  standalone: true,
  templateUrl: './child.html',
  styleUrl: './child.scss'
})
export class Child {

  // C'est ici que l'enfant déclare qu'il ATTEND une donnée "nom"
  // input.required<string>() signifie :
  // - C'est une entrée obligatoire.
  // - Elle doit être de type string.
  // - "nom" est maintenant un Signal en lecture seule !
  nom = input.required<string>();

  // Le nouveau "mégaphone" : un Output qui émettra le nouveau nom (un string)
  // `output<string>()` est la nouvelle façon de créer un @Output avec les Signals.
  demandeChangementNom = output<string>();

  // Une méthode qu'on appellera au clic du bouton
  changerLeNom(): void {
    // On utilise le mégaphone pour émettre l'événement avec la nouvelle valeur 'Bob'
    this.demandeChangementNom.emit('Bob');
  }
}