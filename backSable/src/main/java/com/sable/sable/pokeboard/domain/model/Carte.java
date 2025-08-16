package com.sable.sable.pokeboard.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Représente le concept métier d'une Carte à l'intérieur d'une Liste.
 * C'est un objet de domaine pur.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Carte {

    private Long id;
    private String titre;
    private String description;

    // La référence vers la Liste parente est volontairement omise dans le modèle de domaine.
}
