package com.sable.sable.repository.pokeboard;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sable.sable.pokeboard.adapter.out.persistence.entity.TableauEntity;

@Repository
public interface PokeboardRepository extends JpaRepository<TableauEntity, Long> {
    // We can add custom query methods here later
}