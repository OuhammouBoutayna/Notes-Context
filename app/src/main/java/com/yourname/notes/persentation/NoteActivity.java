package com.yourname.notes.persentation;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.yourname.notes.MyContext;
import com.yourname.notes.R;
import com.yourname.notes.business.AppService;
import com.yourname.notes.business.DefaultAppService;
import com.yourname.notes.business.InvalidNoteException;
import com.yourname.notes.models.Note;
import com.yourname.notes.persentation.actions.NoteAction;

// The Controller of the note page. It touches no widget: its action tells it what the user did, and it decides
public class NoteActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "com.yourname.notes.EXTRA_ID";
    public static final String EXTRA_BACKGROUND = "com.yourname.notes.EXTRA_BACKGROUND";

    private AppService service;
    private NoteAction action;
    private int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);
        service = ((MyContext) this.getApplicationContext()).getAppService();
        action = new NoteAction(this);

        // Only the id and the card colour travel: the note itself comes from the service
        Intent intent = getIntent();
        id = intent.getIntExtra(EXTRA_ID, 0);
        int background = intent.getIntExtra(EXTRA_BACKGROUND, R.drawable.bg_note_butter);
        Note note = service.getNote(id);
        if (note == null) {
            finish();
            return;
        }
        action.showNote(note, background);
    }

    // The user tapped Save
    public void save() {
        String title = action.getTitle();
        String description = action.getDescription();
        try {
            service.updateNote(id, title, description);
            action.toast(R.string.note_saved);
            finish();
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

    // The user tapped Share
    public void share() {
        String text = action.getTitle() + "\n" + action.getDescription();
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, text);
        Intent chooser = Intent.createChooser(send, null);
        startActivity(chooser);
    }

    // The user tapped Back
    public void close() {
        finish();
    }
}
