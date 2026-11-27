import javax.swing.JFrame;
public class Main {
    public static void main(String[] args) {
            JFrame frame = new JFrame("Click Counter");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(new ChordTextFields());
            frame.pack();
            frame.setVisible(true);
    }
}