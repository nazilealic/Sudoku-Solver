import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SudokuGenerator {

    public static boolean generateBoard(int[][] board) {

        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            numbers.add(i);
        }

        for (int row = 0; row < SudokuConstants.SIZE; row++) {
            for (int col = 0; col < SudokuConstants.SIZE; col++) {
                if (board[row][col] == SudokuConstants.EMPTY) {
                    Collections.shuffle(numbers);

                    for (int i = 0; i < numbers.size(); i++) {
                        if (SudokuValidator.isValidMove(board, row, col, numbers.get(i))) {
                            board[row][col] = numbers.get(i);

                            if (generateBoard(board)) {
                                return true;
                            }
                            board[row][col] = SudokuConstants.EMPTY;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static int[][] generatePuzzle(int[][] board, int emptyCells) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < SudokuConstants.SIZE; row++) {
            for (int col = 0; col < SudokuConstants.SIZE; col++) {
                cells.add(new int[] { row, col });
            }
        }

        Collections.shuffle(cells);

        for (int i = 0; i < emptyCells; i++) {
            int[] cell = cells.get(i);
            board[cell[0]][cell[1]] = SudokuConstants.EMPTY;
        }

        return board;
    }

}
