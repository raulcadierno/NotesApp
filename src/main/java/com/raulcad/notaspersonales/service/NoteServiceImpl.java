package com.raulcad.notaspersonales.service;

import com.raulcad.notaspersonales.entity.Note;
import com.raulcad.notaspersonales.repository.NoteRepository;

public class NoteService {

    public NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository){

        this.noteRepository = noteRepository;
    }

    public Note saveNote(Note note){

        noteRepository.save(note);
    }
}
