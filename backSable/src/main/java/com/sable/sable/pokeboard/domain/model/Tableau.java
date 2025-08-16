package com.sable.sable.pokeboard.domain.model;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Représente le concept métier d'un Tableau.
 * C'est un objet de domaine pur, sans dépendance à l'infrastructure.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Tableau {

	private Long id;
	private String nom;

	// En DDD, on préfère référencer les autres "agrégats" (comme l'Utilisateur) par
	// leur ID
	// plutôt que par une liaison directe d'objet.
	private Long proprietaireId;

	@Builder.Default
	private List<Liste> listes = new ArrayList<>();

	// C'est ici que la logique métier du tableau devrait être ajoutée.
	// Par exemple:
	// public void archiver() { ... }
	// public void ajouterListe(Liste liste) { ... }
}
