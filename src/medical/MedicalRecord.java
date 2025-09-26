package medical;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class MedicalRecord {
    private List<String> notes;
    private Date creationDate;

    public MedicalRecord() {
        this.notes = new ArrayList<>();
        this.creationDate = new Date();
    }

    public void addNote(String note) {
        notes.add(new Date() + ": " + note);
    }

    public void displayRecord() {
        System.out.println("Медицинская карта");
        for (String note : notes) {
            System.out.println("- " + note);
        }
    }

    public int getNotesCount() {
        return notes.size();
    }
}
