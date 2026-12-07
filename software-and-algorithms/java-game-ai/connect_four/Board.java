public class Board {
    public static final int ROWS = 6;
    public static final int COLS = 7;
    public static final int EMPTY = 0;
    public static final int PLAYER = 1;  // Human player
    public static final int AI = 2;      // Computer player

    public int[][] grid = new int[ROWS][COLS];

    /**
     * Checks if a move in the given column is valid (not full).
     */
    public boolean isValidMove(int col) {
        return grid[0][col] == EMPTY;
    }

    /**
     * Places a chip for the given player into the specified column.
     * Returns true if move was successful.
     */
    public boolean makeMove(int col, int player) {
        for (int r = ROWS - 1; r >= 0; r--) {
            if (grid[r][col] == EMPTY) {
                grid[r][col] = player;
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if the given player has a winning line (horizontal, vertical, diagonal).
     */
    public boolean checkWin(int player) {
        // Horizontal
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c <= COLS - 4; c++)
                if (grid[r][c] == player && grid[r][c + 1] == player && grid[r][c + 2] == player && grid[r][c + 3] == player)
                    return true;

        // Vertical
        for (int c = 0; c < COLS; c++)
            for (int r = 0; r <= ROWS - 4; r++)
                if (grid[r][c] == player && grid[r + 1][c] == player && grid[r + 2][c] == player && grid[r + 3][c] == player)
                    return true;

        // Diagonal \
        for (int r = 0; r <= ROWS - 4; r++)
            for (int c = 0; c <= COLS - 4; c++)
                if (grid[r][c] == player && grid[r + 1][c + 1] == player && grid[r + 2][c + 2] == player && grid[r + 3][c + 3] == player)
                    return true;

        // Diagonal /
        for (int r = 3; r < ROWS; r++)
            for (int c = 0; c <= COLS - 4; c++)
                if (grid[r][c] == player && grid[r - 1][c + 1] == player && grid[r - 2][c + 2] == player && grid[r - 3][c + 3] == player)
                    return true;

        return false;
    }

    /**
     * Checks if the board is full (tie game).
     */
    public boolean isFull() {
        for (int c = 0; c < COLS; c++)
            if (grid[0][c] == EMPTY)
                return false;
        return true;
    }

    /**
     * Evaluates the board for the AI.
     * Returns high score if AI wins, low score if human wins, otherwise 0.
     */
    private int evaluate(Board board) {
        if (board.checkWin(AI))
            return 1000;
        else if (board.checkWin(PLAYER))
            return -1000;
        else
            return 0;
    }

    /**
     * Creates a deep copy of the current board state.
     */
    public Board copy() {
        Board newBoard = new Board();
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++)
                newBoard.grid[r][c] = this.grid[r][c];
        return newBoard;
    }

    /**
     * Gets the best column for the AI to play using Minimax with alpha-beta pruning.
     */
    public int getBestMove(int depth) {
        int bestScore = Integer.MIN_VALUE;
        int bestCol = 0;

        for (int col = 0; col < COLS; col++) {
            if (!isValidMove(col)) continue;

            Board tempBoard = this.copy();
            tempBoard.makeMove(col, AI);

            int score = minimax(tempBoard, depth - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, false);

            if (score > bestScore) {
                bestScore = score;
                bestCol = col;
            }
        }
        return bestCol;
    }

    /**
     * Minimax recursive function with alpha-beta pruning.
     */
    private int minimax(Board board, int depth, int alpha, int beta, boolean maximizingPlayer) {
        if (depth == 0 || board.checkWin(PLAYER) || board.checkWin(AI) || board.isFull()) {
            return evaluate(board);
        }

        if (maximizingPlayer) {
            int maxEval = Integer.MIN_VALUE;
            for (int col = 0; col < COLS; col++) {
                if (!board.isValidMove(col)) continue;

                Board child = board.copy();
                child.makeMove(col, AI);
                int eval = minimax(child, depth - 1, alpha, beta, false);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (beta <= alpha) break;
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (int col = 0; col < COLS; col++) {
                if (!board.isValidMove(col)) continue;

                Board child = board.copy();
                child.makeMove(col, PLAYER);
                int eval = minimax(child, depth - 1, alpha, beta, true);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if (beta <= alpha) break;
            }
            return minEval;
        }
    }
}
