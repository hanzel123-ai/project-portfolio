import java.util.*;

/**
 * Represents the grid environment containing cells and ants.
 */
class Grid {
    final int SIZE = 20;
    CellType[][] cells;
    List<Ant> ants;
    int homeRow, homeCol;

    public Grid(int antCount) {
        cells = new CellType[SIZE][SIZE];
        ants = new ArrayList<>();
        initEnvironment(antCount);
    }

    /**
     * Initialize the environment: set home, place food, water, and poison, and create initial ants.
     */
    private void initEnvironment(int antCount) {
        Random rand = new Random();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                cells[r][c] = CellType.EMPTY;
            }
        }
        homeRow = SIZE / 2;
        homeCol = SIZE / 2;
        cells[homeRow][homeCol] = CellType.HOME;

        placeRandom(CellType.FOOD, 10);
        placeRandom(CellType.WATER, 10);
        placeRandom(CellType.POISON, 10);

        for (int i = 0; i < antCount; i++) {
            ants.add(new Ant(homeRow, homeCol));
        }
    }

    /**
     * Randomly place a specified number of a given cell type on empty cells.
     */
    private void placeRandom(CellType type, int count) {
        Random rand = new Random();
        for (int i = 0; i < count;) {
            int r = rand.nextInt(SIZE);
            int c = rand.nextInt(SIZE);
            if (cells[r][c] == CellType.EMPTY) {
                cells[r][c] = type;
                i++;
            }
        }
    }

    public CellType getCell(int r, int c) {
        return cells[r][c];
    }

    /**
     * Add a new ant at the home position.
     */
    public void spawnAnt() {
        ants.add(new Ant(homeRow, homeCol));
    }

    /**
     * Update all ants. Uses a copy to avoid concurrent modification.
     */
    public void updateAll() {
        List<Ant> currentAnts = new ArrayList<>(ants);
        for (Ant ant : currentAnts) {
            ant.update(this);
        }
    }

    public List<Ant> getAnts() {
        return ants;
    }
}
