import { Component, signal } from '@angular/core';
import { Child } from '../child/child';


@Component({
  selector: 'app-parent',
  standalone: true,
  imports: [
    Child // On importe l'enfant pour pouvoir l'utiliser dans le HTML
  ],
  templateUrl: './parent.html',
  styleUrl: './parent.scss'
})
export class Parent {
  // C'est notre "donnée originale", la source de vérité.
  // On crée un signal qui contient le nom 'Alice'.
  public nomUtilisateur = signal<string>('Alice');

  // Cette méthode sera appelée quand l'enfant émettra son événement
  onNomChange(nouveauNom: string): void {
    // C'est ici, dans le parent, que la modification a lieu !
    this.nomUtilisateur.set(nouveauNom);
  }
}
