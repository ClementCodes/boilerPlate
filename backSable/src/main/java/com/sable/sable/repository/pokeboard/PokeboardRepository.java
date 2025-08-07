package com.sable.sable.repository.pokeboard;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sable.sable.model.pokeboard.Tableau;

@Repository
public interface PokeboardRepository extends JpaRepository<Tableau, Long> {
    // We can add custom query methods here later
}