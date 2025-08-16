package com.sable.sable.notes.adapter.out.persistence;

import com.sable.sable.notes.adapter.out.persistence.entity.NoteEntity;
import com.sable.sable.notes.adapter.out.persistence.mapper.NoteMapper;
import com.sable.sable.notes.adapter.out.persistence.repository.NoteJpaRepository;
import com.sable.sable.notes.domain.model.Note;
import com.sable.sable.notes.domain.port.out.NoteRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class NotePersistenceAdapter implements NoteRepositoryPort {

    private final NoteJpaRepository noteJpaRepository;
    private final NoteMapper noteMapper;

    @Override
    public List<Note> findAll() {
        return noteJpaRepository.findAll().stream()
                .map(noteMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Note> findById(Long id) {
        return noteJpaRepository.findById(id).map(noteMapper::toDomain);
    }

    @Override
    public Note save(Note note) {
        NoteEntity noteEntity = noteMapper.toEntity(note);
        NoteEntity savedEntity = noteJpaRepository.save(noteEntity);
        return noteMapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        noteJpaRepository.deleteById(id);
    }
}
