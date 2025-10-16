package com.sable.sable.notes.domain.port.in;

import com.sable.sable.notes.domain.model.Note;

import java.util.List;
import java.util.Optional;

public interface NoteUseCase {
    List<Note> getAllNotes();
    Optional<Note> getNoteById(Long id);
    Note createNote(Note note);
    Note updateNote(Long id, Note noteDetails);
    void deleteNote(Long id);
}
