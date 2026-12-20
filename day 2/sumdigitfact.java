import java.util.Scanner;

public class sumdigitfact {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            int fact = 1;

            // Start at 1 and go up to <= digit
            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }

            // Add fact to sum AFTER the factorial loop finishes
            sum = sum + fact;
            n = n / 10;
        }

        System.out.println(sum);
        sc.close();
    }
}