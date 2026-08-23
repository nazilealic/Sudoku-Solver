public class SudokuValidator {
    public static boolean isValidMove(int[][] board, int row, int col, int number) {

        for (int i = 0; i < SudokuConstants.SIZE; i++) {
            if (board[row][i] == number) {
                return false;
            }
        }
        for (int i = 0; i < SudokuConstants.SIZE; i++) {
            if (board[i][col] == number) {
                return false;
            }
        }

        int boxStartCol = col - col % SudokuConstants.BOX_SIZE;
        int boxStartRow = row - row % SudokuConstants.BOX_SIZE;

        for (int i = boxStartRow; i < (boxStartRow + SudokuConstants.BOX_SIZE); i++) {
            for (int j = boxStartCol; j < (boxStartCol + SudokuConstants.BOX_SIZE); j++) {
                if (board[i][j] == number) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isBoardValid(int[][] board) {
        for (int i = 0; i < SudokuConstants.SIZE; i++) {
            for (int j = 0; j < SudokuConstants.SIZE; j++) {

                if (board[i][j] != SudokuConstants.EMPTY) { // sıfırları aynı sayı olarak almasın diye

                    int number = board[i][j];
                    board[i][j] = SudokuConstants.EMPTY;

                    boolean valid = isValidMove(board, i, j, number);
                    board[i][j] = number;

                    if (!valid) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean hasValidStructure(int[][] board) {

        if (board == null || board.length != SudokuConstants.SIZE) { // direkt board.length satır sayısını verir.
                                                                     // board[i].length ise i. satıdaki sütun sayısını
                                                                     // verir.
            return false;
        }

        for (int i = 0; i < SudokuConstants.SIZE; i++) {
            if (board[i] == null || board[i].length != SudokuConstants.SIZE) {
                return false;
            }

            for (int j = 0; j < SudokuConstants.SIZE; j++) {
                if (board[i][j] < SudokuConstants.EMPTY || board[i][j] > SudokuConstants.SIZE) {
                    return false;
                }
            }

        }
        return true;
    }

}
