package com.sable.sable.repository.pokeboard;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sable.sable.pokeboard.domain.model.Liste;

@Repository
public interface ListeRepository extends JpaRepository<Liste, Long> {
    // Gère l'entité "Liste", dont la clé primaire est de type "Long"
}