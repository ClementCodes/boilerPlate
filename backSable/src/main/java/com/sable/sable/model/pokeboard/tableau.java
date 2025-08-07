package com.sable.sable.model.pokeboard;

import java.util.ArrayList;
import java.util.List;

import com.sable.sable.model.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Indique à JPA que cette classe est une table en base de données.
@Table(name = "tableaux") // Spécifie le nom exact de la table.
@Data // Annotation de Lombok qui génère getters, setters, etc.
@Builder // Annotation Lombok pour créer des objets facilement (pattern Builder).
@NoArgsConstructor // Génère un constructeur sans arguments
@AllArgsConstructor // Génère un constructeur avec tous les arguments.
public class Tableau {

	@Id // Marque ce champ comme la clé primaire (identifiant unique).
	@GeneratedValue(strategy = GenerationType.IDENTITY) // L'ID sera auto-généré par la base de données.
	private Long id;

	@Column(nullable = false) // Mappe ce champ à une colonne. `nullable=false` la rend obligatoire.
	private String nom;

	// --- Relations ---

	@ManyToOne(fetch = FetchType.LAZY) // Définit une relation "plusieurs-à-un" : plusieurs tableaux pour UN
	// utilisateur.
	@JoinColumn(name = "user_id", nullable = false) // Spécifie la colonne qui fait le lien (la clé étrangère) et qui s
													// 'appellera donc user_id'.
	private User proprietaire;

	@OneToMany(mappedBy = "tableau", cascade = CascadeType.ALL, orphanRemoval = true) // Définit une relation
	// "un-à-plusieurs" : un tableau
	// pour PLUSIEURS listes.
	@Builder.Default // Assure que la liste est bien initialisée à une liste vide.
	private List<Liste> listes = new ArrayList<>();
}