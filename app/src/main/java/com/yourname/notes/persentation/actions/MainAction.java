package com.yourname.notes.persentation.actions;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.yourname.notes.R;
import com.yourname.notes.models.Note;
import com.yourname.notes.persentation.MainActivity;

import java.util.List;

// The View of the notes screen: only this class touches its widgets. It finds them, fills them, reads them, and
// listens to them: it passes each event to the activity, which decides
public class MainAction {
    private static final int[] NOTE_BACKGROUNDS = {
            R.drawable.bg_note_butter,
            R.drawable.bg_note_mint,
            R.drawable.bg_note_lavender,
            R.drawable.bg_note_peach
    };

    private final MainActivity activity;
    private final EditText editTitle;
    private final EditText editBody;
    private final TextView textError;
    private final TextView textCounter;
    private final TextView textCount;
    private final TextView textEmpty;
    private final LinearLayout notesContainer;

    // Injection: the action receives its activity, it does not create it
    public MainAction(MainActivity activity) {
        this.activity = activity;
        editTitle = activity.findViewById(R.id.editTitle);
        editBody = activity.findViewById(R.id.editBody);
        textError = activity.findViewById(R.id.textError);
        textCounter = activity.findViewById(R.id.textCounter);
        textCount = activity.findViewById(R.id.textCount);
        textEmpty = activity.findViewById(R.id.textEmpty);
        notesContainer = activity.findViewById(R.id.notesContainer);

        // Listening: each event goes to the activity
        activity.findViewById(R.id.buttonAdd).setOnClickListener(v -> activity.addNote());
        activity.findViewById(R.id.buttonClear).setOnClickListener(v -> activity.clear());
        TextWatcher typing = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                activity.typed();
            }
        };
        editTitle.addTextChangedListener(typing);
        editBody.addTextChangedListener(typing);
    }

    public String getTypedTitle() {
        return editTitle.getText().toString();
    }

    public String getTypedDescription() {
        return editBody.getText().toString();
    }

    public void showNotes(List<Note> notes) {
        notesContainer.removeAllViews();
        for (int i = 0; i < notes.size(); i++) {
            showNote(notes.get(i), NOTE_BACKGROUNDS[i % NOTE_BACKGROUNDS.length]);
        }
        textCount.setText(String.valueOf(notes.size()));
        textEmpty.setVisibility(notes.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void showNote(Note note, int background) {
        View card = LayoutInflater.from(activity).inflate(R.layout.item_note, notesContainer, false);
        TextView cardTitle = card.findViewById(R.id.textNoteTitle);
        TextView cardBody = card.findViewById(R.id.textNoteBody);
        cardTitle.setText(note.getTitle());
        cardBody.setText(note.getDescription());
        cardBody.setVisibility(note.getDescription().isEmpty() ? View.GONE : View.VISIBLE);
        card.setBackgroundResource(background);
        card.setOnClickListener(v -> activity.openNote(note.getId(), background));
        card.setOnLongClickListener(v -> {
            activity.deleteNote(note.getId());
            return true;
        });
        notesContainer.addView(card);
    }

    public void showCounter(int length, boolean nearLimit) {
        textCounter.setText(activity.getString(R.string.counter, length));
        int colour = nearLimit ? R.color.error : R.color.muted;
        textCounter.setTextColor(activity.getColor(colour));
    }

    public void showError(int message) {
        textError.setText(message);
        textError.setVisibility(View.VISIBLE);
    }

    public void hideError() {
        textError.setVisibility(View.GONE);

    }
    public void clearComposer() {
        editTitle.setText("");
        editBody.setText("");
    }

    public void toast(int message) {
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
    }
}
