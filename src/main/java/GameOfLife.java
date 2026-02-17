import java.util.Arrays;

public class GameOfLife {

    public static void gameOfLife(int[][] board) {

        int m = board.length;
        int n = board[0].length;

        // Copy original board
        int[][] original = new int[m][n];

        for (int i = 0; i < m; i++) {
            original[i] = Arrays.copyOf(board[i], n);
        }

        // 8 Directions
        int[][] directions = {
                {-1, -1}, {-1, 0}, {-1, 1},
                { 0, -1},          { 0, 1},
                { 1, -1}, { 1, 0}, { 1, 1}
        };

        // Traverse each cell
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int liveNeighbors = 0;

                // Count neighbors
                for (int[] dir : directions) {
                    int ni = i + dir[0];
                    int nj = j + dir[1];

                    if (ni >= 0 && ni < m && nj >= 0 && nj < n) {
                        if (original[ni][nj] == 1) {
                            liveNeighbors++;
                        }
                    }
                }

                // Apply rules

                // Rule 1 & 3: Underpopulation / Overpopulation
                if (original[i][j] == 1 && liveNeighbors < 2) {
                    board[i][j] = 0;
                }
                else if (original[i][j] == 1 && liveNeighbors > 3) {
                    board[i][j] = 0;
                }

                // Rule 2: Survival
                else if (original[i][j] == 1 &&
                        (liveNeighbors == 2 || liveNeighbors == 3)) {
                    board[i][j] = 1;
                }

                // Rule 4: Reproduction
                else if (original[i][j] == 0 && liveNeighbors == 3) {
                    board[i][j] = 1;
                }
            }
        }
    }

    // Utility to print board
    public static void printBoard(int[][] board) {
        for (int[] row : board) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] board = {
                {0, 1, 0},
                {0, 1, 0},
                {0, 1, 0}
        };

        System.out.println("Original:");
        printBoard(board);

        gameOfLife(board);

        System.out.println("\nNext Generation:");
        printBoard(board);
    }
}
