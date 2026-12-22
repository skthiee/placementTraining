import java.util.Scanner;

public class onlyAlpha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        boolean isOnlyAlpha = true;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) {
                isOnlyAlpha= false;
                break;
            }
        }

        if (isOnlyAlpha) {
            System.out.println("alphabet");
        } else {
            System.out.println("no alphabet");
        }
    }
    
}
