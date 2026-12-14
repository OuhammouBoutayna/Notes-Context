package com.yourname.notes.business;

import com.yourname.notes.models.Note;

import java.util.List;

public interface AppService {

    List<Note> getAllNotes();    // newest first

    Note getNote(int id);        // null when no note has this id

    Note createNote(String title, String description) throws InvalidNoteException;

    void updateNote(int id, String title, String description) throws InvalidNoteException;

    void deleteNote(int id);

}
