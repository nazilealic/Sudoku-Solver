public class SudokuSolver {
    public static boolean solveBoard(int[][] board) {

        if (!SudokuValidator.hasValidStructure(board)) {
            return false;
        }

        for (int i = 0; i < SudokuConstants.SIZE; i++) {
            for (int j = 0; j < SudokuConstants.SIZE; j++) {
                if (board[i][j] == SudokuConstants.EMPTY) {

                    for (int number = 1; number <= SudokuConstants.SIZE; number++) {
                        if (SudokuValidator.isValidMove(board, i, j, number)) {
                            board[i][j] = number;
                            if (solveBoard(board)) {
                                return true;
                            }
                            board[i][j] = SudokuConstants.EMPTY;

                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
