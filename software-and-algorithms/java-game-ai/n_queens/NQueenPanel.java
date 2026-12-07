import javax.swing.*;
import java.awt.*;

/**
 * Panel to visualize the N-Queens board.
 */
public class NQueenPanel extends JPanel {
    private int[] state;

    public NQueenPanel(int[] state) {
        this.state = state;
        setPreferredSize(new Dimension(600, 600));
    }

    /**
     * Set new state and repaint the board.
     */
    public void setState(int[] newState) {
        this.state = newState;
        repaint();
    }

    /**
     * Update state and repaint (called during solving).
     */
    public void updateState(int[] newState) {
        this.state = newState;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (state == null) return;

        int n = state.length;
        int cellSize = Math.min(getWidth(), getHeight()) / n;

        // Draw chessboard
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if ((r + c) % 2 == 0) g.setColor(Color.WHITE);
                else g.setColor(Color.GRAY);
                g.fillRect(c * cellSize, r * cellSize, cellSize, cellSize);
            }
        }

        // Draw queens
        g.setColor(Color.RED);
        for (int c = 0; c < n; c++) {
            int row = state[c];
            if (row >= 0) {
                g.fillOval(c * cellSize + 5, row * cellSize + 5, cellSize - 10, cellSize - 10);
            }
        }
    }
}
