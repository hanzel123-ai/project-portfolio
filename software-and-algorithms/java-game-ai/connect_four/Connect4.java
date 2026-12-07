import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Main Connect4 game class with Swing UI.
 */
public class Connect4 extends JFrame {
    private Board board;
    private boolean gameOver = false;

    public Connect4() {
        board = new Board();

        setTitle("Connect 4 - Minimax AI");
        setSize(700, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        BoardPanel panel = new BoardPanel();
        add(panel);

        // Handle mouse click events
        panel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (gameOver) return;

                int col = e.getX() / (panel.getWidth() / Board.COLS);

                if (board.isValidMove(col)) {
                    board.makeMove(col, Board.PLAYER);

                    if (board.checkWin(Board.PLAYER)) {
                        JOptionPane.showMessageDialog(panel, "You win!");
                        gameOver = true;
                    } else if (board.isFull()) {
                        JOptionPane.showMessageDialog(panel, "It's a tie!");
                        gameOver = true;
                    } else {
                        // AI move
                        int aiCol = board.getBestMove(4); // Depth cutoff = 4
                        board.makeMove(aiCol, Board.AI);

                        if (board.checkWin(Board.AI)) {
                            JOptionPane.showMessageDialog(panel, "AI wins!");
                            gameOver = true;
                        } else if (board.isFull()) {
                            JOptionPane.showMessageDialog(panel, "It's a tie!");
                            gameOver = true;
                        }
                    }
                    panel.repaint();
                }
            }
        });
    }

    /**
     * Custom JPanel to draw the game board.
     */
    private class BoardPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.setColor(new Color(30, 144, 255)); // Blue board background
            g.fillRect(0, 0, getWidth(), getHeight());

            int cellWidth = getWidth() / Board.COLS;
            int cellHeight = getHeight() / Board.ROWS;

            for (int r = 0; r < Board.ROWS; r++) {
                for (int c = 0; c < Board.COLS; c++) {
                    int x = c * cellWidth;
                    int y = r * cellHeight;

                    g.setColor(Color.WHITE);
                    g.fillOval(x + 5, y + 5, cellWidth - 10, cellHeight - 10);

                    if (board.grid[r][c] == Board.PLAYER) {
                        g.setColor(Color.RED);  // Human player piece
                        g.fillOval(x + 5, y + 5, cellWidth - 10, cellHeight - 10);
                    } else if (board.grid[r][c] == Board.AI) {
                        g.setColor(Color.BLACK);  // AI piece
                        g.fillOval(x + 5, y + 5, cellWidth - 10, cellHeight - 10);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Connect4 frame = new Connect4();
            frame.setVisible(true);
        });
    }
}
