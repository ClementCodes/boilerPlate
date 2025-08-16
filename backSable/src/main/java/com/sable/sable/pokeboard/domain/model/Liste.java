package com.sable.sable.pokeboard.domain.model;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Représente le concept métier d'une Liste à l'intérieur d'un Tableau.
 * C'est un objet de domaine pur.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Liste {

    private Long id;
    private String nom;

    @Builder.Default
    private List<Carte> cartes = new ArrayList<>();

    // La référence vers le Tableau parent est volontairement omise dans le modèle
    // de domaine
    // pour renforcer les limites de l'agrégat. On manipule une Liste toujours
    // à travers son Tableau.
}
