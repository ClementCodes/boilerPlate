package com.sable.sable.pokeboard.adapter.out.persistence.repository;

import com.sable.sable.pokeboard.adapter.out.persistence.entity.CarteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarteJpaRepository extends JpaRepository<CarteEntity, Long> {
}
