package com.sable.sable.pokeboard.adapter.out.persistence.repository;

import com.sable.sable.pokeboard.adapter.out.persistence.entity.ListeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ListeJpaRepository extends JpaRepository<ListeEntity, Long> {
}
