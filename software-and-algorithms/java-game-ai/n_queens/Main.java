import javax.swing.*;

/**
 * Entry point to start the application.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(NQueenFrame::new);
    }
}
