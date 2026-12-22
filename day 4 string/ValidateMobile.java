import java.util.Scanner;

public class ValidateMobile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        boolean isValid = (s.length() == 10);

        if (isValid) {
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (!(ch >= '0' && ch <= '9')) {
                    isValid = false;
                    break;
                }
            }
        }

        if (isValid) {
            System.out.println("Valid Mobile Number");
        } else {
            System.out.println("Invalid Mobile Number");
        }

        sc.close();
    }
}