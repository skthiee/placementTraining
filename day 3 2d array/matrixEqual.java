import java.util.Scanner;

public class MatrixEqual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read dimensions for A and B
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        if (r1 != r2 || c1 != c2) {
            System.out.println("Not Equal");
            sc.close();
            return;
        }

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];

        // 1. Read Matrix A
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // 2. Read Matrix B
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        // 3. Check equality using a flag
        boolean isEqual = true;
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                if (A[i][j] != B[i][j]) {
                    isEqual = false;
                    break;
                }
            }
            if (!isEqual) break;
        }

        // 4. Print result once
        if (isEqual) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }

        sc.close();
    }
}