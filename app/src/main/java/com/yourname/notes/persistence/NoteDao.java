package com.yourname.notes.persistence;

import com.yourname.notes.models.Note;

import java.util.List;

public interface NoteDao {
    List<Note> getAll();         // a new list of every note, oldest first: the caller may change it

    Note get(int id);            // null when no note has this id

    Note save(Note note);        // stores a new note, gives it its id, returns it

    boolean update(Note note);   // false when no note has this id

    boolean delete(int id);      // false when no note has this id
}