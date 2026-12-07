/**
 * AI logic using Minimax algorithm with depth cutoff.
 */
public class AI {

    /**
     * Returns the best column for the computer (player 2) to play.
     *
     * @param board The current game board.
     * @param depth The depth cutoff for minimax.
     * @return The best column index.
     */
    public static int findBestMove(Board board, int depth) {
        int bestScore = Integer.MIN_VALUE;
        int bestCol = 0;

        // Try each possible column
        for (int col = 0; col < Board.COLS; col++) {
            Board newBoard = board.copy();  // Use custom copy method instead of clone
            if (newBoard.makeMove(col, 2)) { // Try move for computer (player 2)
                int score = minimax(newBoard, depth - 1, false);
                if (score > bestScore) {
                    bestScore = score;
                    bestCol = col;
                }
            }
        }
        return bestCol;
    }

    /**
     * Minimax recursive evaluation with depth limit.
     *
     * @param board        Current board state.
     * @param depth        Remaining depth to search.
     * @param isMaximizing Whether it's maximizing (computer) turn.
     * @return Evaluation score.
     */
    private static int minimax(Board board, int depth, boolean isMaximizing) {
        if (board.checkWin(2)) return 1000; // AI wins
        if (board.checkWin(1)) return -1000; // Human wins
        if (board.isFull() || depth == 0) return 0; // Tie or cutoff

        if (isMaximizing) {
            int maxEval = Integer.MIN_VALUE;
            for (int col = 0; col < Board.COLS; col++) {
                Board newBoard = board.copy();
                if (newBoard.makeMove(col, 2)) {
                    int eval = minimax(newBoard, depth - 1, false);
                    maxEval = Math.max(maxEval, eval);
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (int col = 0; col < Board.COLS; col++) {
                Board newBoard = board.copy();
                if (newBoard.makeMove(col, 1)) {
                    int eval = minimax(newBoard, depth - 1, true);
                    minEval = Math.min(minEval, eval);
                }
            }
            return minEval;
        }
    }
}
