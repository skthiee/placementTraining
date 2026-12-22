import java.util.Scanner;

public class onlyNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        boolean isOnlyNumbers = true;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!(c >= '0' && c <= '9')) {
                isOnlyNumbers = false;
                break;
            }
        }

        if (isOnlyNumbers) {
            System.out.println("numbers");
        } else {
            System.out.println("nonumbers");
        }

        sc.close();
    }
}