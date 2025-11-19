package com.raulcad.notaspersonales.service;

import com.raulcad.notaspersonales.model.Note;
import com.raulcad.notaspersonales.exceptions.NoteNotFoundException;
import com.raulcad.notaspersonales.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    public final NoteRepository noteRepository;

    @Override
    @Transactional
    public Note saveNote(Note note){

        log.info("Creating note with title: {}", note.getTitle());
        Note addedNote = noteRepository.save(note);
        log.info("Created note with title: {}", addedNote.getTitle());

        return addedNote;
    }

    @Override
    @Transactional
    public Note updateNote(Long id, Note note) {

        log.info("Updating note with title: {}", note.getTitle());
        Note addedNote = noteRepository.save(note);
        log.info("Updated note with title: {}", addedNote.getTitle());

        return addedNote;
    }

    @Override
    @Transactional
    public List<Note> getAllNotes() {

        log.info("Getting all notes");
        List<Note> notes = noteRepository.findAll();
        log.info("All notes fetched");

        return notes;
    }

    @Override
    @Transactional
    public Note getNoteById(Long id) {

        log.info("Getting note with ID {}", id);
        Note note = noteRepository.findById(id)
            .orElseThrow(() -> {
                log.info("Note with id {} not found", id);
                return new NoteNotFoundException(id);
            });
        log.info("Getting note with ID {}", id);

        return note;
    }

    @Override
    @Transactional
    public void deleteNoteById(Long id) {

        log.info("Deleting note with ID: {}", id);

        if (!noteRepository.existsById(id)) {
            log.error("The note with id {} doesn´t exist", id);
            throw new NoteNotFoundException(id);
        }

        noteRepository.deleteById(id);
        log.info("Note with ID: {} deleted succesfully", id);
    }
}
