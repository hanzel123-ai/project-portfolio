import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.PriorityQueue;

import javax.swing.JFrame;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Astar class implementing the A* pathfinding algorithm using Swing for visualization.
 */
public class Astar {

    /**
     * Starts the A* pathfinding process.
     *
     * @param grid 2D array of cells representing the grid
     * @param start Starting cell
     * @param goal Goal cell
     * @param frame JFrame used to repaint the visualization
     */
    public static void findPath(Cell[][] grid, Cell start, Cell goal, JFrame frame) {
        // Priority queue to hold open nodes (sorted by fCost)
        PriorityQueue<Node> openSet = new PriorityQueue<>();
        // Set to keep track of visited cells
        Set<Cell> closedSet = new HashSet<>();
        // Add starting node
        openSet.add(new Node(start, null, 0, heuristic(start, goal)));

        // Swing Timer to animate the search process step by step
        new Timer(50, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (openSet.isEmpty()) {
                    // Stop if no path found
                    ((Timer) e.getSource()).stop();
                    System.out.println("No path found.");
                    return;
                }

                // Get node with lowest fCost
                Node current = openSet.poll();
                closedSet.add(current.cell);

                // Check if goal reached
                if (current.cell == goal) {
                    // Reconstruct path by marking parent cells
                    while (current.parent != null && current.parent.cell != start) {
                        current.parent.cell.isPath = true;
                        current = current.parent;
                    }
                    ((Timer) e.getSource()).stop();
                    frame.repaint();
                    return;
                }

                // Check and add neighbors
                for (Cell neighbor : getNeighbors(grid, current.cell)) {
                    if (!closedSet.contains(neighbor) && !neighbor.isObstacle) {
                        int tentativeG = current.gCost + neighbor.terrain.cost;
                        Node neighborNode = new Node(neighbor, current, tentativeG, heuristic(neighbor, goal));
                        openSet.add(neighborNode);
                    }
                }

                // Repaint the frame to update visualization
                frame.repaint();
            }
        }).start();
    }

    /**
     * Heuristic function: Manhattan distance between two cells.
     */
    static int heuristic(Cell a, Cell b) {
        return Math.abs(a.row - b.row) + Math.abs(a.col - b.col);
    }

    /**
     * Get valid neighbor cells (up, down, left, right).
     */
    static List<Cell> getNeighbors(Cell[][] grid, Cell cell) {
        List<Cell> list = new ArrayList<>();
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] d : dirs) {
            int nr = cell.row + d[0];
            int nc = cell.col + d[1];
            if (nr >= 0 && nr < Main.SIZE && nc >= 0 && nc < Main.SIZE) {
                list.add(grid[nr][nc]);
            }
        }
        return list;
    }
}

/**
 * Node class used for A* algorithm.
 * Represents a single cell with costs and parent for path reconstruction.
 */
class Node implements Comparable<Node> {
    Cell cell;
    Node parent;
    int gCost; // Cost from start to this node
    int fCost; // Total estimated cost (gCost + heuristic)

    Node(Cell c, Node p, int g, int h) {
        cell = c;
        parent = p;
        gCost = g;
        fCost = g + h;
    }

    @Override
    public int compareTo(Node o) {
        return Integer.compare(this.fCost, o.fCost);
    }
}
