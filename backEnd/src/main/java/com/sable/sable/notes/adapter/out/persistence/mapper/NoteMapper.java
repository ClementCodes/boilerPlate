package com.sable.sable.notes.adapter.out.persistence.mapper;

import com.sable.sable.notes.domain.model.Note;
import com.sable.sable.notes.adapter.out.persistence.entity.NoteEntity;
import org.springframework.stereotype.Component;

@Component
public class NoteMapper {

    public NoteEntity toEntity(Note note) {
        if (note == null) {
            return null;
        }
        return new NoteEntity(note.getId(), note.getTitle(), note.getContent());
    }

    public Note toDomain(NoteEntity noteEntity) {
        if (noteEntity == null) {
            return null;
        }
        return new Note(noteEntity.getId(), noteEntity.getTitle(), noteEntity.getContent());
    }
}
