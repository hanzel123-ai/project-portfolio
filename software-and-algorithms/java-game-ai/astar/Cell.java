import java.awt.*;

/**
 * Represents each cell in the grid.
 */
public class Cell {
    int row, col;
    boolean isStart = false, isGoal = false, isObstacle = false, isPath = false;
    TerrainType terrain = TerrainType.OPEN;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Draw the cell based on its state and terrain type.
     */
    void draw(Graphics g) {
        if (isStart) g.setColor(Color.BLUE);
        else if (isGoal) g.setColor(Color.RED);
        else if (isPath) g.setColor(Color.YELLOW);
        else if (isObstacle) g.setColor(Color.BLACK);
        else if (terrain == TerrainType.OPEN) g.setColor(Color.WHITE);
        else if (terrain == TerrainType.GRASS) g.setColor(Color.GREEN);
        else if (terrain == TerrainType.SWAMP) g.setColor(new Color(34, 139, 34));

        g.fillRect(col * Main.CELL_SIZE, row * Main.CELL_SIZE, Main.CELL_SIZE, Main.CELL_SIZE);
        g.setColor(Color.GRAY);
        g.drawRect(col * Main.CELL_SIZE, row * Main.CELL_SIZE, Main.CELL_SIZE, Main.CELL_SIZE);
    }

    /**
     * Cycle terrain type: Open -> Grass -> Swamp -> Open.
     */
    void cycleTerrain() {
        if (terrain == TerrainType.OPEN) terrain = TerrainType.GRASS;
        else if (terrain == TerrainType.GRASS) terrain = TerrainType.SWAMP;
        else terrain = TerrainType.OPEN;
    }
}
