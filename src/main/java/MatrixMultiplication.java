public class MatrixMultiplication {

    public static int[][] multiply(int[][] A, int[][] B) {

        // Edge Case 1: Null check
        if (A == null || B ==  null)
            throw new IllegalArgumentException("Matrices cannot be null");


        int m = A.length;
        int n = A[0].length;
        int p = B[0].length;
        // Edge Case 2: check rectangular validity
        for (int[] row : A)
            if (row.length != n)
                throw new IllegalArgumentException("Matrix A is irregular");

        for (int[] row : B)
            if(row.length != p)
                throw new IllegalArgumentException("Matrix B is irregular");

        // Edge Cae 3: Multiplication compatibility
        if ( n != B.length)
            throw new IllegalArgumentException("can not multiply: Columns of A != Rows of B");

        // Result matrix
        int[][] C = new int[m][p];

        // Triple loop multiplication
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return C;


    }


    public static void printMatrix(int[][] matrix) {

        for (int[] row : matrix) {
            for (int val : row)
                System.out.println(val + " ");
            System.out.println();
        }
    }


    public static void main(String[] args) {
        int[][] A = {{1,2},{3,4}};
        int[][] B = {{5,6},{7,8}};


        System.out.println("Matrix A:");
        printMatrix(A);

        System.out.println("\nMatrix B: ");
        printMatrix(B);

        int[][] result = multiply(A, B);

        System.out.println("\nResult Matrix: ");
        printMatrix(result);
    }
}
