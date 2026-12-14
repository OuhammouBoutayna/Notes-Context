package com.yourname.notes.persistence;

import com.yourname.notes.models.Note;

import java.util.ArrayList;
import java.util.List;

// A storage in memory: a list. Gone when the app's process ends.
public class NoteDaoMemory implements NoteDao {
    private final List<Note> notes = new ArrayList<>();
    private int nextId = 1;

    public NoteDaoMemory() {
        notes.add(new Note(nextId++, "Groceries", "Bread, milk, eggs"));
        notes.add(new Note(nextId++, "Call Yasmine", "About the trip on Saturday"));
        notes.add(new Note(nextId++, "Lab report", "Send it before Friday"));
    }

    @Override
    public List<Note> getAll() {
        List<Note> copies = new ArrayList<>();
        for (Note note : notes) {
            copies.add(copy(note));
        }
        return copies;
        //return notes;
    }

    @Override
    public Note get(int id) {
        for (Note note : notes) {
            if (note.getId() == id) {
                return copy(note);
            }
        }
        return null;
    }

    @Override
    public Note save(Note note) {
        note.setId(nextId++);
        notes.add(copy(note));
        return note;
    }

    @Override
    public boolean update(Note note) {
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).getId() == note.getId()) {
                notes.set(i, copy(note));
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        return notes.removeIf(note -> note.getId() == id);
    }

    // A copy, like a database gives: changing it changes nothing stored
    private Note copy(Note note) {
        return new Note(note.getId(), note.getTitle(), note.getDescription());
    }
}