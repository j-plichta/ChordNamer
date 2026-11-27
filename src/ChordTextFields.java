import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
/**
 * Creates a panel for the user to input the values
 * needed to generate the chord
 *
 * @author jplichta@purdue.edu
 *
 * @version 1.0
 */

public class ChordTextFields extends JPanel{
    private String bassNote = "";
    private int scaleDegree;
    private String key = "";

    public JTextField keyField = new JTextField(20);
    keyField.addActionListener(e -> {
        key = keyField.getText();
    });
    JLabel keyQuestion = new JLabel("What key are we in?");
        String bassInput = IO.readln("What note is the bass player playing?\n");
        String notesInput = IO.readln("Enter the notes of the chord separated by spaces\n");
        String[] chordNotes = keyInput.split(" ");
        String note1 = chordNotes[0];
        String note2 = chordNotes[1];
        String note3 = chordNotes[2];
        String note4 = chordNotes[3];

}
