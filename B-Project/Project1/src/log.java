import java.awt.EventQueue;
import javax.swing.JFrame;

public class log {

    private JFrame frame;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    log window = new log();
                    window.initialize(); // Initialize the window after log object creation
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public log() {
        // Nothing in the constructor
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true); // Now make the frame visible here
    }
}
