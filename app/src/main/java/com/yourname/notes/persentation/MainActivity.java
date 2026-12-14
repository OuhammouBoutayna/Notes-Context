package com.yourname.notes.persentation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.yourname.notes.MyContext;
import com.yourname.notes.R;
import com.yourname.notes.business.AppService;
import com.yourname.notes.business.DefaultAppService;
import com.yourname.notes.business.InvalidNoteException;
import com.yourname.notes.models.Note;
import com.yourname.notes.persistence.NoteDao;
import com.yourname.notes.persistence.NoteDaoMemory;
import com.yourname.notes.persentation.actions.MainAction;
import android.content.Intent;

import java.util.List;

// The Controller of the notes screen. It touches no widget: its action tells it what the user did, and it decides:
// it asks the service, then tells its action what to show
public class MainActivity extends AppCompatActivity {
    private AppService service;
    private MainAction action;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Context context = this.getApplicationContext();
        MyContext myContext =(MyContext) context;
        service = myContext.getAppService();
        action = new MainAction(this);
    }

    // Each time the screen comes back
    @Override
    protected void onResume() {
        super.onResume();
        List<Note> notes = service.getAllNotes();
        action.showNotes(notes);
    }

    // The user tapped Add
    public void addNote() {
        String title = action.getTypedTitle();
        String description = action.getTypedDescription();
        try {
            service.createNote(title, description);
            action.clearComposer();
            action.toast(R.string.note_added);
            List<Note> notes = service.getAllNotes();
            action.showNotes(notes);
        } catch (InvalidNoteException e) {
            // The message is the broken rule's name ("TITLE_EMPTY"...): valueOf gives the Reason back
            String message = e.getMessage();
            InvalidNoteException.Reason reason = InvalidNoteException.Reason.valueOf(message);
            // The controller picks the words, the view shows them
            switch (reason) {
                case TITLE_EMPTY:
                    action.showError(R.string.error_no_title);
                    break;
                case TITLE_TAKEN:
                    action.showError(R.string.error_title_taken);
                    break;
                case DESCRIPTION_TOO_LONG:
                    action.showError(R.string.error_too_long);
                    break;
            }
        }
    }

    // The user typed in a field
    public void typed() {
        String description = action.getTypedDescription();
        int length = description.length();
        action.showCounter(length, length >= 120);
        action.hideError();
    }

    // The user tapped Clear
    public void clear() {
        action.clearComposer();
    }

    // The user held a card
    public void deleteNote(int id) {
        service.deleteNote(id);
        action.toast(R.string.note_deleted);
        List<Note> notes = service.getAllNotes();
        action.showNotes(notes);
    }
    public void openNote(int id, int background) {
        Intent intent = new Intent(this, NoteActivity.class);
        intent.putExtra(NoteActivity.EXTRA_ID, id);
        intent.putExtra(NoteActivity.EXTRA_BACKGROUND, background);
        startActivity(intent);
    }
}
