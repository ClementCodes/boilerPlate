package com.sable.sable.model.pokeboard;

import java.util.ArrayList;
import java.util.List;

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
@Table(name = "listes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Liste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    // La liste appartient à un tableau
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tableau_id", nullable = false)
    private Tableau tableau;

    // Une liste contient plusieurs cartes
    @OneToMany(mappedBy = "liste", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Carte> cartes = new ArrayList<>();
}