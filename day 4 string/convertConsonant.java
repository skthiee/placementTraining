import java.util.Scanner;

public class convertConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            boolean isletter = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
            boolean isVowel = (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                               ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U');

            if (isletter && !isVowel) {
                result = result + '#';
            } else {
                result = result + ch;
            }
        }

        System.out.println(result);
        sc.close();
    }
}