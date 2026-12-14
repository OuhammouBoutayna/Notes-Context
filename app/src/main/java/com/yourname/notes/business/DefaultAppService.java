package com.yourname.notes.business;

import com.yourname.notes.models.Note;
import com.yourname.notes.persistence.NoteDao;

import java.util.Collections;
import java.util.List;

public class DefaultAppService implements AppService {
    public static final int MAX_DESCRIPTION = 140;
    private static DefaultAppService instance = null;
    // Bridge: the service holds a storage without knowing which one
    private static NoteDao dao;

    public static void init(NoteDao dao){
        DefaultAppService.dao=dao;
    }
    public static DefaultAppService getInstance(){
        if(instance == null){
            instance = new DefaultAppService();
        }
        return instance;
    }
    // Injection: the service receives its storage, it does not create it
    private DefaultAppService() {
    }

    @Override
    public List<Note> getAllNotes() {
        List<Note> notes = dao.getAll();
        Collections.reverse(notes);
        return notes;
    }

    @Override
    public Note getNote(int id) {
        return dao.get(id);
    }

    @Override
    public Note createNote(String title, String description) throws InvalidNoteException {
        Note note = new Note(0, title.trim(), description.trim());
        check(note);
        return dao.save(note);
    }

    @Override
    public void updateNote(int id, String title, String description) throws InvalidNoteException {
        Note note = new Note(id, title.trim(), description.trim());
        check(note);
        dao.update(note);
    }

    @Override
    public void deleteNote(int id) {
        dao.delete(id);
    }

    // The app's rules: no storage knows them
    private void check(Note note) throws InvalidNoteException {
        if (note.getTitle().isEmpty()) {
            throw new InvalidNoteException(InvalidNoteException.Reason.TITLE_EMPTY);
        }
        if (note.getDescription().length() > MAX_DESCRIPTION) {
            throw new InvalidNoteException(InvalidNoteException.Reason.DESCRIPTION_TOO_LONG);
        }
        for (Note other : dao.getAll()) {
            if (other.getId() != note.getId() && other.getTitle().equalsIgnoreCase(note.getTitle())) {
                throw new InvalidNoteException(InvalidNoteException.Reason.TITLE_TAKEN);
            }
        }
    }
}
