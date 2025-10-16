package com.sable.sable.notes.domain.port.out;

import com.sable.sable.notes.domain.model.Note;

import java.util.List;
import java.util.Optional;

public interface NoteRepositoryPort {
    List<Note> findAll();
    Optional<Note> findById(Long id);
    Note save(Note note);
    void deleteById(Long id);
}
