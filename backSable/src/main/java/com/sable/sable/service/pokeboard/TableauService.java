package com.sable.sable.service.pokeboard;

import com.sable.sable.dto.pokeboard.TableauDetailDTO;

public interface TableauService {

    /**
     * Récupère un tableau par son ID, avec toutes ses listes et cartes associées.
     * 
     * @param id L'identifiant du tableau à rechercher.
     * @return Le DTO contenant les détails complets du tableau.
     */
    TableauDetailDTO getTableauDetailById(Long id);

    // On ajoutera d'autres méthodes ici plus tard (créer, modifier, etc.)
}