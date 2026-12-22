import java.util.Scanner;

public class ValidateEmail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();

        int atCount = 0;
        int atIndex = -1;
        boolean hasSpace = false;

        for (int i = 0; i < email.length(); i++) {
            char ch = email.charAt(i);
            if (ch == '@') {
                atCount++;
                atIndex = i;
            }
            if (ch == ' ') {
                hasSpace = true;
            }
        }

        int dotAfterAt = -1;
        if (atIndex != -1) {
            for (int i = atIndex + 1; i < email.length(); i++) {
                if (email.charAt(i) == '.') {
                    dotAfterAt = i;
                    break;
                }
            }
        }

        boolean isValid = !hasSpace
                && atCount == 1
                && atIndex > 0
                && dotAfterAt > atIndex + 1
                && dotAfterAt < email.length() - 1;

        if (isValid) {
            System.out.println("Valid Email");
        } else {
            System.out.println("Invalid Email");
        }

        sc.close();
    }
}