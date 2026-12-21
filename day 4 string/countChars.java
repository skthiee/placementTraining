import java.util.Scanner;

public class countChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int alphabets = 0;
        int numbers = 0;
        int specials = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                alphabets++;
            } else if (ch >= '0' && ch <= '9') {
                numbers++;
            } else if (ch != ' ') {
                specials++;
            }
        }

        System.out.println("Alphabets:" + alphabets + ", Numbers:" + numbers + ", Specials:" + specials);
        sc.close();
    }
}