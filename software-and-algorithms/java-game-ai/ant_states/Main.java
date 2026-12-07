import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Main class to run the ant FSM simulation using Swing.
 */
public class Main extends JFrame {
    private static final int SIZE = 20;
    private static final int CELL_SIZE = 30;
    private Grid grid;

    public Main(int antCount) {
        setTitle("Ant Simulation - FSM (Swing)");
        setSize(SIZE * CELL_SIZE + 20, SIZE * CELL_SIZE + 40);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        grid = new Grid(antCount);

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGrid(g);
            }
        };
        panel.setPreferredSize(new Dimension(SIZE * CELL_SIZE, SIZE * CELL_SIZE));

        add(panel);

        // Swing Timer to update the simulation and repaint
        new Timer(300, e -> {
            grid.updateAll();
            panel.repaint();
        }).start();

        setVisible(true);
    }

    /**
     * Draw the entire grid and ants on top.
     */
    private void drawGrid(Graphics g) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                CellType type = grid.getCell(r, c);
                switch (type) {
                    case EMPTY -> g.setColor(Color.WHITE);
                    case FOOD -> g.setColor(Color.ORANGE);
                    case WATER -> g.setColor(Color.CYAN);
                    case POISON -> g.setColor(Color.RED);
                    case HOME -> g.setColor(Color.GREEN);
                }
                g.fillRect(c * CELL_SIZE, r * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(c * CELL_SIZE, r * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }

        // Draw ants
        List<Ant> ants = grid.getAnts();
        for (Ant ant : ants) {
            if (ant.state != AntState.DEAD) {
                g.setColor(Color.BLACK);
                g.fillOval(ant.col * CELL_SIZE + 6, ant.row * CELL_SIZE + 6, CELL_SIZE - 12, CELL_SIZE - 12);
            }
        }
    }

    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Enter starting number of ants:");
        int antCount = Integer.parseInt(input);
        new Main(antCount);
    }
}
