import java.util.*;

/**
 * N-Queens solver using MRV heuristic with backtracking.
 */
public class NQueenMRVSolver {
    private int size;
    private int[] state;

    public NQueenMRVSolver(int size) {
        this.size = size;
        this.state = new int[size];
        Arrays.fill(state, -1); // Initialize as empty
    }

    /**
     * Check if placing queen at (col, row) is safe.
     */
    private boolean isSafe(int[] board, int col, int row) {
        for (int c = 0; c < col; c++) {
            if (board[c] == row || Math.abs(board[c] - row) == Math.abs(c - col))
                return false;
        }
        return true;
    }

    /**
     * Solve the problem recursively using MRV heuristic.
     */
    public boolean solveWithMRV(int col, NQueenPanel panel) {
        if (col >= size) return true; // Solved

        List<Integer> rows = getSortedRows(col);
        for (int row : rows) {
            if (isSafe(state, col, row)) {
                state[col] = row;
                panel.updateState(Arrays.copyOf(state, size));
                sleep();

                if (solveWithMRV(col + 1, panel))
                    return true;

                state[col] = -1; // Backtrack
                panel.updateState(Arrays.copyOf(state, size));
            }
        }
        return false;
    }

    /**
     * Return list of rows for MRV (can be shuffled or sorted).
     */
    private List<Integer> getSortedRows(int col) {
        List<Integer> rows = new ArrayList<>();
        for (int r = 0; r < size; r++) rows.add(r);
        // Here you could sort based on possible conflicts (MRV)
        return rows;
    }

    /**
     * Delay for visualization.
     */
    private void sleep() {
        try { Thread.sleep(50); } catch (InterruptedException ignored) {}
    }

    public int[] getState() {
        return state;
    }
}
