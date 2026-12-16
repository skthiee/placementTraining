import java.util.Scanner;

public class maxnumsIfElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        // Maximum of 2 numbers
        if (a > b) {
            System.out.println(a);
        } else {
            System.out.println(b);
        }

        // Maximum of 3 numbers
        if (a >= b && a >= c) {
            System.out.println(a);
        } else if (b >= a && b >= c) {
            System.out.println(b);
        } else {
            System.out.println(c);
        }

        // Maximum of 4 numbers
        if (a >= b && a >= c && a >= d) {
            System.out.println("Maximum: " + a);
        } else if (b >= a && b >= c && b >= d) {
            System.out.println("Maximum: " + b);
        } else if (c >= a && c >= b && c >= d) {
            System.out.println("Maximum: " + c);
        } else {
            System.out.println("Maximum: " + d);
        }
    }
}