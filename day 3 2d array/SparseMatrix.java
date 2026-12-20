import java.util.Scanner;

public class SparseMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] A = new int[r][c];
        int zeroCount = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if(A[i][j] == 0)
                    zeroCount++;

            }
        }
        if(zeroCount> r*c/2)
            System.out.println("Sparse");
        else
            System.out.println("Not sparse");

       
    }
}