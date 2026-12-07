import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Main class to create the Swing window and handle grid logic for A* Pathfinding.
 */
public class Main extends JFrame {
    static final int SIZE = 16;      // Grid size (16 x 16)
    static final int CELL_SIZE = 30; // Pixel size of each cell
    Cell[][] grid = new Cell[SIZE][SIZE];
    Cell start = null, goal = null;

    public Main() {
        setTitle("A* Pathfinding (Swing)");
        setSize(SIZE * CELL_SIZE + 20, SIZE * CELL_SIZE + 70);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initGrid(); // Initialize grid cells

        // Panel to draw cells
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                for (int r = 0; r < SIZE; r++) {
                    for (int c = 0; c < SIZE; c++) {
                        grid[r][c].draw(g);
                    }
                }
            }
        };

        panel.setPreferredSize(new Dimension(SIZE * CELL_SIZE, SIZE * CELL_SIZE));

        // Mouse listener to handle clicks on the grid
        panel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;
                if (row < SIZE && col < SIZE) {
                    Cell cell = grid[row][col];
                    if (SwingUtilities.isLeftMouseButton(e)) {
                        // Left click: set start, goal, or change terrain
                        if (start == null) {
                            start = cell;
                            cell.isStart = true;
                        } else if (goal == null && cell != start) {
                            goal = cell;
                            cell.isGoal = true;
                        } else {
                            cell.cycleTerrain();
                        }
                    } else if (SwingUtilities.isRightMouseButton(e)) {
                        // Right click: set as obstacle
                        cell.isObstacle = true;
                    }
                    repaint();
                }
            }
        });

        // Button to start A* pathfinding
        JButton btn = new JButton("Find Path");
        btn.addActionListener(e -> {
            if (start != null && goal != null) {
                Astar.findPath(grid, start, goal, this);
            }
        });

        add(panel, BorderLayout.CENTER);
        add(btn, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Initialize grid with default cells.
     */
    void initGrid() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = new Cell(r, c);
            }
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
