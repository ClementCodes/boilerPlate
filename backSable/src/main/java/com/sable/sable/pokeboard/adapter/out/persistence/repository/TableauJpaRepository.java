package com.sable.sable.pokeboard.adapter.out.persistence.repository;

import com.sable.sable.pokeboard.adapter.out.persistence.entity.TableauEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TableauJpaRepository extends JpaRepository<TableauEntity, Long> {
    // Cette interface hérite de toutes les méthodes CRUD de base de JpaRepository
    // pour l'entité TableauEntity.
}
