package Matrix.Medium;

public class ValidSudoku {

    public boolean isValidSudoku(char[][] board) {
        int[][] rows = new int[9][9];
        int[][] columns = new int[9][9];

        int[][][] squares = new int[3][3][9];

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '.') {
                    continue;
                }

                int currentNumber = board[i][j] - '1';
                if(rows[i][currentNumber] != 0 || columns[j][currentNumber] != 0 || squares[i / 3][j / 3][currentNumber] != 0) {
                    return false;
                } else {
                    rows[i][currentNumber] = 1;
                    columns[j][currentNumber] = 1;
                    squares[i / 3][j / 3][currentNumber] = 1;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        ValidSudoku s = new ValidSudoku();
        System.out.println(s.isValidSudoku(board));
    }

}
