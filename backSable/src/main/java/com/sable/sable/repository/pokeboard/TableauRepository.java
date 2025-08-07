package com.sable.sable.repository.pokeboard;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sable.sable.model.pokeboard.Tableau;

@Repository // Indique à Spring que cette interface est un bean de type Repository
public interface TableauRepository extends JpaRepository<Tableau, Long> {
    // La magie opère ici !
    // En étendant JpaRepository, on hérite automatiquement de méthodes comme :
    // - save(Tableau tableau)
    // - findById(Long id)
    // - findAll()
    // - deleteById(Long id)
    // Et bien d'autres... sans écrire une seule ligne d'implémentation !
}