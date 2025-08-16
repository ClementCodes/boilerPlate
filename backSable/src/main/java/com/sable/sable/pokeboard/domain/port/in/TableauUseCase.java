package com.sable.sable.pokeboard.domain.port.in;

import com.sable.sable.pokeboard.adapter.in.web.dto.TableauDetailDTO;

/**
 * Port d'entrée (Driving Port) pour les cas d'utilisation liés aux Tableaux.
 * Définit les fonctionnalités que l'application expose au monde extérieur.
 */
public interface TableauUseCase {

    /**
     * Récupère les détails d'un tableau par son identifiant.
     *
     * @param id L'identifiant du tableau.
     * @return Le DTO contenant les détails du tableau.
     */
    TableauDetailDTO getTableauDetailById(Long id);

    // D'autres cas d'utilisation (ex: createTableau, updateTableau) seraient ajoutés ici.
}
