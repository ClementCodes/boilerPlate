package com.sable.sable.notes.adapter.out.persistence.repository;

import com.sable.sable.notes.adapter.out.persistence.entity.NoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteJpaRepository extends JpaRepository<NoteEntity, Long> {
}