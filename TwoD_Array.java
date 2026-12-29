
public class TwoD_Array {

    // 1. Spiral Matrix
    public static void Spiral_Matrix(int arr[][]) {

        if (arr == null || arr.length == 0 || arr[0].length == 0) {
            return;
        }

        int first_row = 0;
        int first_col = 0;
        int last_row = arr.length - 1;
        int last_col = arr[0].length - 1;

        while (first_col <= last_col && first_row <= last_row) {

            // Top
            for (int i = first_col; i <= last_col; i++) {
                System.out.print(arr[first_row][i] + " ");
            }

            // Right
            for (int i = first_row + 1; i <= last_row; i++) {
                System.out.print(arr[i][last_col] + " ");
            }

            // Bottom (only if another row exists)
            if (first_row < last_row) {
                for (int i = last_col - 1; i >= first_col; i--) {
                    System.out.print(arr[last_row][i] + " ");
                }
            }

            // Left (only if another column exists)
            if (first_col < last_col) {
                for (int i = last_row - 1; i > first_row; i--) {
                    System.out.print(arr[i][first_col] + " ");
                }
            }

            first_row++;
            first_col++;
            last_row--;
            last_col--;
        }
    }


    // 2. Diagonal Sum (Square Matrix)
    public static int Diagonal_Sum(int arr[][]) {

        if (arr == null || arr.length == 0) {
            return 0;
        }

        int sum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            // Primary diagonal
            sum += arr[i][i];

            // Secondary diagonal
            if (i != n - i - 1) {
                sum += arr[i][n - i - 1];
            }
        }

        return sum;
    }


    // 3. Search in Sorted Matrix
    public static boolean Search_Sorted_Matrix(int arr[][], int target) {

        if (arr == null || arr.length == 0 || arr[0].length == 0) {
            return false;
        }

        int row = 0;
        int col = arr[0].length - 1;

        while (row < arr.length && col >= 0) {

            if (arr[row][col] == target) {
                return true;
            }

            else if (arr[row][col] < target) {
                row++;
            }

            else {
                col--;
            }
        }

        return false;
    }


    public static void main(String args[]) {

        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        Spiral_Matrix(arr);

        System.out.println();

        System.out.println("Diagonal Sum: " + Diagonal_Sum(arr));

        System.out.println("Search Result: " + Search_Sorted_Matrix(arr, 10));
    }
}
