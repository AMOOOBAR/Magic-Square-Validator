import java.util.Scanner;

public class MagicSquareValidator {

    public static boolean isMagicSquare(int[][] a, int n) {

        // Check numbers from 1 to n*n
        boolean[] seen = new boolean[n * n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                int num = a[i][j];

                if (num < 1 || num > n * n)
                    return false;

                if (seen[num])
                    return false;

                seen[num] = true;
            }
        }

        // Calculate first row sum
        int magicSum = 0;

        for (int j = 0; j < n; j++) {
            magicSum += a[0][j];
        }

        // Check row sums
        for (int i = 0; i < n; i++) {

            int rowSum = 0;

            for (int j = 0; j < n; j++) {
                rowSum += a[i][j];
            }

            if (rowSum != magicSum)
                return false;
        }

        // Check column sums
        for (int j = 0; j < n; j++) {

            int colSum = 0;

            for (int i = 0; i < n; i++) {
                colSum += a[i][j];
            }

            if (colSum != magicSum)
                return false;
        }

        // Check both diagonals
        int d1 = 0, d2 = 0;

        for (int i = 0; i < n; i++) {
            d1 += a[i][i];
            d2 += a[i][n - 1 - i];
        }

        if (d1 != magicSum || d2 != magicSum)
            return false;

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order of matrix: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Invalid matrix order");
            sc.close();
            return;
        }

        int[][] a = new int[n][n];

        System.out.println("Enter matrix elements:");

        // Input matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Display matrix
        System.out.println("\nEntered Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        // Validate Magic Square
        if (isMagicSquare(a, n)) {
            System.out.println("\nIt is a Magic Square");
        } else {
            System.out.println("\nIt is NOT a Magic Square");
        }

        sc.close();
    }
}