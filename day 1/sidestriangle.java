import java.util.Scanner;

public class sidestriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0 && (a + b > c) && (b + c > a) && (a + c > b)) {
            System.out.println("Triangle is possible");
        } else {
            System.out.println("Triangle is not possible");
        }
    }
}