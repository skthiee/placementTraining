import java.util.Scanner;

public class splitPhone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String phone = sc.next();

        if (phone.length() == 10) {
            String formatted = phone.substring(0, 3) + "-" + phone.substring(3, 6) + "-" + phone.substring(6, 10);
            System.out.println(formatted);
        } else {
            System.out.println("Invalid phone number (must be 10 digits)");
        }

        sc.close();
    }
}