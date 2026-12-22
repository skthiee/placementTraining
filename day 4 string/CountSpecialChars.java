import java.util.Scanner;

public class CountSpecialChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            boolean isLetter = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
            boolean isDigit = (ch >= '0' && ch <= '9');

            if (!isLetter && !isDigit && ch != ' ') {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}