import java.util.Scanner;

public class transpose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] A = new int[r][c];
        int[][] T = new int[c][r];

        // 1. Read Matrix A
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // 2. Build Transpose (swap row and column indices)
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                T[j][i] = A[i][j];
            }
        }

        // 3. Print T (c rows, r columns)
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                System.out.print(T[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}