import java.util.Scanner;

public class countoddevendigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int odddigit = 0;
        int evendigit = 0;

        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 == 0) {
                evendigit++;
            } else {
                odddigit++;
            }
            n = n / 10;
        }

        System.out.println("Odd = " + odddigit + ", Even = " + evendigit);
        sc.close();
    }
}