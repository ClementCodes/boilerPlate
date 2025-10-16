package com.sable.sable.notes.application;

import com.sable.sable.notes.domain.model.Note;
import com.sable.sable.notes.domain.port.in.NoteUseCase;
import com.sable.sable.notes.domain.port.out.NoteRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NoteService implements NoteUseCase {

    private final NoteRepositoryPort noteRepositoryPort;

    @Override
    public List<Note> getAllNotes() {
        return noteRepositoryPort.findAll();
    }

    @Override
    public Optional<Note> getNoteById(Long id) {
        return noteRepositoryPort.findById(id);
    }

    @Override
    public Note createNote(Note note) {
        return noteRepositoryPort.save(note);
    }

    @Override
    public Note updateNote(Long id, Note noteDetails) {
        return noteRepositoryPort.findById(id).map(existingNote -> {
            existingNote.setTitle(noteDetails.getTitle());
            existingNote.setContent(noteDetails.getContent());
            return noteRepositoryPort.save(existingNote);
        }).orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
    }

    @Override
    public void deleteNote(Long id) {
        noteRepositoryPort.findById(id).ifPresent(note -> noteRepositoryPort.deleteById(id));
    }
}
