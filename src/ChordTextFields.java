import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Synthesizer;
/**
 * Creates a panel for the user to input the values
 * needed to generate the chord
 *
 * @author jplichta@purdue.edu
 *
 * @version 1.0
 */

public class ChordTextFields extends JPanel{

    public String bassNote = "";
    public String key = "";
    public String note1;
    public String note2;
    public String note3;
    public String note4;
    public String[] chordNotes = new String[4];

    private final ChordLogic logic = new ChordLogic();

    public ChordTextFields() {
        Components.keyQuestion = new JLabel("What key are we in?");
        Components.keyField = new JTextField(2);
        Components.bassQuestion = new JLabel("What note is the bass playing?");
        Components.bassField = new JTextField(2);
        Components.notesField1 = new JTextField(2);
        Components.notesField2 = new JTextField(2);
        Components.notesField3 = new JTextField(2);
        Components.notesField4 = new JTextField(2);
        Components.notesQuestion1 = new JLabel("Enter note 1");
        Components.notesQuestion2 = new JLabel("Enter note 2");
        Components.notesQuestion3 = new JLabel("Enter note 3");
        Components.notesQuestion4 = new JLabel("Enter note 4");
        Components.runButton = new JButton("Name My Chord");
        Components.resultPanel = new JPanel();
        Components.ChordAnswer = new JLabel();
        Components.relativeChordAnswer = new JLabel();

        add(Components.keyQuestion);
        add(Components.keyField);
        add(Components.bassQuestion);
        add(Components.bassField);
        add(Components.notesQuestion1);
        add(Components.notesField1);
        add(Components.notesQuestion2);
        add(Components.notesField2);
        add(Components.notesQuestion3);
        add(Components.notesField3);
        add(Components.notesQuestion4);
        add(Components.notesField4);
        add(Components.runButton);
        Components.keyField.addActionListener(e -> {
            key = Components.keyField.getText();
        });
        Components.bassField.addActionListener(e -> {
            bassNote = Components.bassField.getText();
        });
        Components.runButton.addActionListener(e -> {
            key = Components.keyField.getText();
            bassNote = Components.bassField.getText();
            note1 = Components.notesField1.getText();
            chordNotes[0] = note1;
            note2 = Components.notesField2.getText();
            chordNotes[1] = note2;
            note3 = Components.notesField3.getText();
            chordNotes[2] = note3;
            note4 = Components.notesField4.getText();
            chordNotes[3] = note4;
            if (bassNote.isBlank() || key.isBlank() ||
                    note1.isBlank() || note2.isBlank() ||
                    note3.isBlank() || note4.isBlank()) {
                Components.ChordAnswer.setText("Please Fill Out All Fields");
                return;
            }
            if (logic.getChordName(chordNotes, bassNote).isEmpty()) {
                Components.ChordAnswer.setText("Chord Type Not Supported, Try Again.");
                return;
            }
            Components.ChordAnswer.setText("Potential Chord: " + logic.getChordName(chordNotes, bassNote));
            Components.relativeChordAnswer.setText("Relative to the Key: " + logic.getRelativeChordName(chordNotes, bassNote, key));
            //play the sound
            try {
                playChord(bassNote, chordNotes);
            } catch (Exception e1){
                Components.ChordAnswer.setText("Audio Unavailable");
            }
        });
        Components.resultPanel.add(Components.ChordAnswer);
        Components.resultPanel.add(Components.relativeChordAnswer);
        add(Components.resultPanel);
        Components.notesField1.addActionListener(e -> {
            note1 = Components.notesField1.getText();
        });
        Components.notesField2.addActionListener(e -> {
            note2 = Components.notesField2.getText();
        });
        Components.notesField3.addActionListener(e -> {
            note3 = Components.notesField3.getText();
        });
        Components.notesField4.addActionListener(e -> {
            note4 = Components.notesField4.getText();
        });

    }
    //scheduled feature: play the chord when the user hits run
    private void playChord(String bassNote, String[] chordNotes)
            throws MidiUnavailableException {
        int bassPitch = 48 + logic.noteToNumber(bassNote) - 1;
        int[] pitches = new int[chordNotes.length];

        for (int i = 0; i < chordNotes.length; i++) {
            pitches[i] = 60 + logic.noteToNumber(chordNotes[i]) - 1;
        }

        Synthesizer synth = MidiSystem.getSynthesizer();
        synth.open();

        MidiChannel channel = synth.getChannels()[0];
        channel.programChange(2); // selects a cool piano
        channel.noteOn(bassPitch, 85);
        for (int pitch : pitches) {
            channel.noteOn(pitch, 75);
        }

        javax.swing.Timer stop = new javax.swing.Timer(900, e -> {
            channel.allNotesOff();
            synth.close();
        });
        stop.setRepeats(false);
        stop.start();
    }



}
