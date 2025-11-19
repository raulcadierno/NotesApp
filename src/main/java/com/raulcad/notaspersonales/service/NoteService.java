package com.raulcad.notaspersonales.service;

import com.raulcad.notaspersonales.model.Note;

import java.util.List;

public interface NoteService {

    Note saveNote(Note note);
    Note updateNote(Long id, Note note);
    List<Note> getAllNotes();
    Note getNoteById(Long id);
    void deleteNoteById(Long id);
}
