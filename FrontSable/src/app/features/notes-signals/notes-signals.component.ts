import { Component, signal, effect } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NoteService } from '../../shared/services/note.service';
import { Note } from '../../shared/models/note.model';

@Component({
  selector: 'app-notes-signals',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './notes-signals.component.html',
  styleUrls: ['./notes-signals.component.scss']
})
export class NotesSignalsComponent {
  notes = signal<Note[]>([]);
  newNoteTitle = signal('');
  newNoteContent = signal('');
  editingNoteId = signal<number | null>(null);

  constructor(private noteService: NoteService) {
    effect(() => {
      console.log('Current Notes:', this.notes());
    });
    this.loadNotes();
  }

  loadNotes(): void {
    this.noteService.getNotes().subscribe({
      next: (data) => this.notes.set(data),
      error: (err) => console.error('Error loading notes:', err)
    });
  }

  addNote(): void {
    const newNote: Note = {
      title: this.newNoteTitle(),
      content: this.newNoteContent()
    };
    this.noteService.createNote(newNote).subscribe({
      next: (note) => {
        this.notes.update(notes => [...notes, note]);
        this.newNoteTitle.set('');
        this.newNoteContent.set('');
      },
      error: (err) => console.error('Error adding note:', err)
    });
  }

  editNote(note: Note): void {
    this.editingNoteId.set(note.id || null);
    this.newNoteTitle.set(note.title);
    this.newNoteContent.set(note.content);
  }

  updateNote(): void {
    if (this.editingNoteId()) {
      const updatedNote: Note = {
        id: this.editingNoteId(),
        title: this.newNoteTitle(),
        content: this.newNoteContent()
      };
      this.noteService.updateNote(this.editingNoteId()!, updatedNote).subscribe({
        next: (note) => {
          this.notes.update(notes => notes.map(n => n.id === note.id ? note : n));
          this.cancelEdit();
        },
        error: (err) => console.error('Error updating note:', err)
      });
    }
  }

  cancelEdit(): void {
    this.editingNoteId.set(null);
    this.newNoteTitle.set('');
    this.newNoteContent.set('');
  }

  deleteNote(id: number): void {
    this.noteService.deleteNote(id).subscribe({
      next: () => {
        this.notes.update(notes => notes.filter(note => note.id !== id));
      },
      error: (err) => console.error('Error deleting note:', err)
    });
  }
}
