import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapp.Note;

public class NoteViewModel extends ViewModel {
    private MutableLiveData<List<Note>> notes;

    public NoteViewModel() {
        notes = new MutableLiveData<>();
        notes.setValue(new ArrayList<>());
    }

    public LiveData<List<Note>> getNotes() {
        return notes;
    }

    public void addNote(Note note) {
        List<Note> currentNotes = notes.getValue();
        if (currentNotes != null) {
            currentNotes.add(note);
            notes.setValue(currentNotes);
        }
    }

    public void removeNote(Note note) {
        List<Note> currentNotes = notes.getValue();
        if (currentNotes != null) {
            currentNotes.remove(note);
            notes.setValue(currentNotes);
        }
    }
}
