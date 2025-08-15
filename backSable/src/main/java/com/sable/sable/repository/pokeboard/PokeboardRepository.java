package com.sable.sable.repository.pokeboard;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sable.sable.pokeboard.domain.model.Tableau;

@Repository
public interface PokeboardRepository extends JpaRepository<Tableau, Long> {
    // We can add custom query methods here later
}