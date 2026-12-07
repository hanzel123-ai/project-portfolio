import java.util.*;

/**
 * N-Queens solver using Hill Climbing with random restart.
 */
public class NQueenSolver {
    private int size;
    private int[] state;
    private Random rand = new Random();

    public NQueenSolver(int size) {
        this.size = size;
        this.state = new int[size];
        randomState();
    }

    /**
     * Get current board state.
     */
    public int[] getState() {
        return state;
    }

    /**
     * Generate a random state (randomly place queens in each column).
     */
    private void randomState() {
        for (int col = 0; col < size; col++) {
            state[col] = rand.nextInt(size);
        }
    }

    /**
     * Compute number of conflicts (attacks) in current state.
     */
    private int computeConflicts(int[] board) {
        int conflicts = 0;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (board[i] == board[j]) conflicts++;
                if (Math.abs(board[i] - board[j]) == Math.abs(i - j)) conflicts++;
            }
        }
        return conflicts;
    }

    /**
     * Solve the problem using hill climbing with random restart.
     */
    public void solveWithHillClimbing(NQueenPanel panel) {
        int maxRestart = 1000;

        for (int restart = 0; restart < maxRestart; restart++) {
            randomState();
            int conflicts = computeConflicts(state);

            while (conflicts > 0) {
                int[] bestState = Arrays.copyOf(state, size);
                int bestConflicts = conflicts;
                boolean improved = false;

                // Try moving each queen to each row in its column
                for (int col = 0; col < size; col++) {
                    int originalRow = state[col];

                    for (int row = 0; row < size; row++) {
                        if (row == originalRow) continue;
                        state[col] = row;
                        int newConflicts = computeConflicts(state);
                        if (newConflicts < bestConflicts) {
                            bestConflicts = newConflicts;
                            bestState = Arrays.copyOf(state, size);
                            improved = true;
                        }
                    }
                    state[col] = originalRow; // restore
                }

                state = bestState;
                conflicts = bestConflicts;
                panel.updateState(state);
                sleep();
                if (!improved) break; // Stuck in local optimum
            }

            if (conflicts == 0) {
                System.out.println("Solved after " + (restart + 1) + " restarts!");
                return;
            }
        }

        System.out.println("Failed to solve after max restarts.");
    }

    /**
     * Delay for visualization.
     */
    private void sleep() {
        try { Thread.sleep(50); } catch (InterruptedException ignored) {}
    }
}
