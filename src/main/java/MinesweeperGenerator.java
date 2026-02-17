public class MinesweeperGenerator {

    // 8 Directions
    private static final int[][] DIRS = {
            {-1,-1}, {-1,0}, {-1,1},
            {0,-1},          {0,1},
            {1,-1},  {1,0},  {1,1}
    };

    public static char[][] generateBoard(char[][] board) {

        // Edge Case 1: Null or empty
        if (board == null || board.length == 0)
            throw new IllegalArgumentException(
                    "Board is empty"
            );

        int m = board.length;
        int n = board[0].length;

        char[][] result = new char[m][n];

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (board[i][j] == 'M') {

                    result[i][j] = 'M';

                } else if (board[i][j] == 'E') {

                    int count =
                            countMines(board, i, j);

                    result[i][j] =
                            (char) (count + '0');
                }
            }
        }

        return result;
    }

    // Count adjacent mines
    private static int countMines(
            char[][] board,
            int row,
            int col
    ) {

        int m = board.length;
        int n = board[0].length;
        int count = 0;

        for (int[] dir : DIRS) {

            int newRow = row + dir[0];
            int newCol = col + dir[1];

            // Boundary check
            if (newRow >= 0 && newRow < m &&
                    newCol >= 0 && newCol < n &&
                    board[newRow][newCol] == 'M') {

                count++;
            }
        }

        return count;
    }

    // Utility print
    public static void printBoard(char[][] board) {

        for (char[] row : board) {
            for (char c : row)
                System.out.print(c + " ");
            System.out.println();
        }
    }

    // Driver
    public static void main(String[] args) {

        char[][] board = {
                {'E','E','E'},
                {'E','M','E'},
                {'E','E','E'}
        };

        System.out.println("Original:");
        printBoard(board);

        char[][] result =
                generateBoard(board);

        System.out.println("\nGenerated:");
        printBoard(result);
    }
}
