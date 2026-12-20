import java.util.Scanner;

public class mergeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();

        String merged = s1 + s2;
        System.out.println(merged);

        sc.close();
    }
}