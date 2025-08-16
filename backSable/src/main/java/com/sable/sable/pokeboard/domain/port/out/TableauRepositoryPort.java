package com.sable.sable.pokeboard.domain.port.out;

import com.sable.sable.pokeboard.domain.model.Tableau;
import java.util.Optional;

/**
 * Port de sortie (Driven Port) pour la persistance des Tableaux.
 * L'application utilise ce port pour parler à la base de données,
 * sans savoir comment elle est implémentée.
 */
public interface TableauRepositoryPort {

    /**
     * Trouve un tableau par son identifiant.
     *
     * @param id L'identifiant du tableau.
     * @return Un Optional contenant le Tableau s'il est trouvé.
     */
    Optional<Tableau> findById(Long id);

    /**
     * Sauvegarde un tableau.
     *
     * @param tableau Le tableau à sauvegarder.
     * @return Le tableau sauvegardé.
     */
    Tableau save(Tableau tableau);

    // D'autres méthodes comme deleteById, findAll, etc. pourraient être ajoutées ici.
}
