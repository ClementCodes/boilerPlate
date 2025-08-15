package com.sable.sable.pokeboard.adapter.out.persistence.entity;

import java.util.ArrayList;
import java.util.List;

import com.sable.sable.auth.adapter.out.persistence.entity.UserEntity;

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

/**
 * Représente un tableau dans la base de données.
 * Cette classe est une entité JPA.
 */
@Entity
@Table(name = "tableaux")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TableauEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String nom;

	// Note: L'entité User devra également être gérée dans cette nouvelle
	// architecture.
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private UserEntity proprietaire;

	// TODO: Le type de cette liste devrait être List<ListeEntity>
	@OneToMany(mappedBy = "tableau", cascade = CascadeType.ALL, orphanRemoval = true)
	@Builder.Default
	private List<ListeEntity> listes = new ArrayList<>();
}
