public class GameOfLife {

    public void gameOfLife(int[][] board) {
        
        //Any live cell with fewer than two live neighbors dies as if caused by under-population.
        //Any live cell with two or three live neighbors lives on to the next generation.
        //Any live cell with more than three live neighbors dies, as if by over-population.
        //Any dead cell with exactly three live neighbors becomes a live cell, as if by reproduction.

        for(int i=0; i < board.length; i++) {
            for(int j=0; j < board[i].length; j++) {
                
                int numberOfAliveNeighbours = getAliveNeighbours(board, i, j);

                if (board[i][j] % 2 == 1 && numberOfAliveNeighbours == 2 || numberOfAliveNeighbours == 3) {
                    board[i][j]+= 2;
                } else if (board[i][j] % 2 == 0 && numberOfAliveNeighbours == 3) {
                    board[i][j]+= 2;
                }

            }
        }

        for(int i=0; i < board.length; i++) {
            for(int j=0; j < board[i].length; j++) {
                if (board[i][j] > 1) {
                    board[i][j] = 1;
                } else {
                    board[i][j] = 0;
                }
            }
        }
    }

    public int getAliveNeighbours(int[][] board, int row, int column) {
        int numberOfAliveNeighbours = 0;

        if (row > 0) {
            numberOfAliveNeighbours+= board[row - 1][column] % 2;
            if (column > 0) {
                numberOfAliveNeighbours+= board[row - 1][column - 1] % 2;
            }
            if (column < board[row].length - 1) {
                numberOfAliveNeighbours+= board[row - 1][column + 1] % 2;
            }
        }

        if (row < board.length - 1) {
            numberOfAliveNeighbours+= board[row + 1][column] % 2;
            if (column > 0) {
                numberOfAliveNeighbours+= board[row + 1][column - 1] % 2;
            }
            if (column < board[row].length - 1) {
                numberOfAliveNeighbours+= board[row + 1][column + 1] % 2;
            }
        }

        if (column > 0) {
            numberOfAliveNeighbours+= board[row][column - 1] % 2;
        }

        if (column < board[row].length - 1) {
            numberOfAliveNeighbours+= board[row][column + 1] % 2;
        }

        return numberOfAliveNeighbours;
    }

    public static void main(String[] args) {
        int[][] board = new int[][]{{0, 1, 0}, {0, 0, 1}, {1, 1, 1}, {0, 0, 0}};
        GameOfLife s = new GameOfLife();
        s.gameOfLife(board);
    }

}
