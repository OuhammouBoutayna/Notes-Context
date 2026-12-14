package com.yourname.notes.persentation.actions;

import android.widget.EditText;
import android.widget.Toast;

import com.yourname.notes.R;
import com.yourname.notes.models.Note;
import com.yourname.notes.persentation.NoteActivity;

// The View of the note page: only this class touches its widgets, and it passes each tap to the activity
public class NoteAction {
    private final NoteActivity activity;
    private final EditText textTitle;
    private final EditText textBody;

    public NoteAction(NoteActivity activity) {
        this.activity = activity;
        textTitle = activity.findViewById(R.id.textTitle);
        textBody = activity.findViewById(R.id.textBody);

        // Listening: each tap goes to the activity
        activity.findViewById(R.id.buttonSave).setOnClickListener(v -> activity.save());
        activity.findViewById(R.id.buttonShare).setOnClickListener(v -> activity.share());
        activity.findViewById(R.id.buttonBack).setOnClickListener(v -> activity.close());
    }

    public void showNote(Note note, int background) {
        textTitle.setText(note.getTitle());
        textBody.setText(note.getDescription());
        activity.findViewById(R.id.noteSheet).setBackgroundResource(background);
    }

    public String getTitle() {
        return textTitle.getText().toString();
    }

    public String getDescription() {
        return textBody.getText().toString();
    }

    public void showError(int message) {
        Toast.makeText(activity, message, Toast.LENGTH_LONG).show();
    }

    public void toast(int message) {
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
    }
}
