package com.sable.sable.repository.pokeboard;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sable.sable.pokeboard.domain.model.Carte;

@Repository
public interface CarteRepository extends JpaRepository<Carte, Long> {
    // Gère l'entité "Carte", dont la clé primaire est de type "Long"
}