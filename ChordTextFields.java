import javax.swing.JPanel;

public class ChordTextFields extends JPanel{
    private int scaleDegree;
    private String key = "";

        String keyInput = IO.readln("What key are we in?\n");
        String bassInput = IO.readln("What note is the bass player playing?\n");
        String notesInput = IO.readln("Enter the notes of the chord separated by spaces\n");
        String[] chordNotes = keyInput.split(" ");
        String note1 = chordNotes[0];
        String note2 = chordNotes[1];
        String note3 = chordNotes[2];
        String note4 = chordNotes[3];
    public int getScaleDegree(String chordNotes[]) {
        return 0;
    }
}
