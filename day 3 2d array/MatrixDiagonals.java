import java.util.Scanner;

public class MatrixDiagonals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] A = new int[n][n];

        // 1. Read the n x n matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // 2. Print Main Diagonal (i == j)
        System.out.print("Main Diagonal: ");
        for (int i = 0; i < n; i++) {
            System.out.print(A[i][i] + " ");
        }
        System.out.println();

        // 3. Print Secondary Diagonal (i + j == n - 1)
        System.out.print("Secondary Diagonal: ");
        for (int i = 0; i < n; i++) {
            System.out.print(A[i][n - 1 - i] + " ");
        }
        System.out.println();

        sc.close();
    }
}