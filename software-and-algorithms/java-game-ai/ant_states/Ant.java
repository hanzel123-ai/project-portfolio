import java.awt.Point;
import java.util.*;

/**
 * Represents a single ant in the simulation.
 */
class Ant {
    int row, col;
    AntState state;
    Stack<Point> pathToHome = new Stack<>();

    public Ant(int row, int col) {
        this.row = row;
        this.col = col;
        this.state = AntState.SEARCH_FOOD;
    }

    /**
     * Update the ant's state and perform actions based on its current state.
     */
    public void update(Grid grid) {
        if (state == AntState.DEAD) return;

        CellType cell = grid.getCell(row, col);

        // If ant steps on poison, it dies
        if (cell == CellType.POISON) {
            state = AntState.DEAD;
            return;
        }

        switch (state) {
            case SEARCH_FOOD -> {
                if (cell == CellType.FOOD) {
                    // Found food, start returning home
                    state = AntState.RETURN_HOME;
                    pathToHome.clear();
                } else {
                    moveRandom(grid);
                }
            }
            case RETURN_HOME -> {
                if (cell == CellType.HOME) {
                    // Arrived home, becomes thirsty and spawns a new ant
                    state = AntState.SEARCH_WATER;
                    grid.spawnAnt();
                } else {
                    moveToward(grid.homeRow, grid.homeCol);
                }
            }
            case SEARCH_WATER -> {
                if (cell == CellType.WATER) {
                    // Found water, resume searching for food
                    state = AntState.SEARCH_FOOD;
                } else {
                    moveRandom(grid);
                }
            }
        }
    }

    /**
     * Move one step toward a target row and column.
     */
    private void moveToward(int targetRow, int targetCol) {
        if (row < targetRow) row++;
        else if (row > targetRow) row--;
        else if (col < targetCol) col++;
        else if (col > targetCol) col--;
    }

    /**
     * Move randomly to an adjacent cell.
     */
    private void moveRandom(Grid grid) {
        Random rand = new Random();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        int dir = rand.nextInt(4);
        int newRow = row + dr[dir];
        int newCol = col + dc[dir];
        if (newRow >= 0 && newRow < grid.SIZE && newCol >= 0 && newCol < grid.SIZE) {
            row = newRow;
            col = newCol;
        }
    }
}
