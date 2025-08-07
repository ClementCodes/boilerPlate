package com.sable.sable.model.pokeboard;

import java.util.ArrayList; // <-- On importe ton User existant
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

@Entity
@Table(name = "tableaux") // C'est le nom de la table en base de données
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Tableau {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    // Chaque tableau appartient à UN propriétaire (User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User proprietaire;

    // Un tableau peut avoir PLUSIEURS listes
    @OneToMany(mappedBy = "tableau", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Liste> listes = new ArrayList<>();
}