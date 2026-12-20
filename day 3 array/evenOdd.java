import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class evenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evens.add(arr[i]);
            } else {
                odds.add(arr[i]);
            }
        }

        System.out.print("Even: ");
        for (int i = 0; i < evens.size(); i++) {
            System.out.print(evens.get(i) + " ");
        }

        System.out.print("\nOdd: ");
        for (int i = 0; i < odds.size(); i++) {
            System.out.print(odds.get(i) + " ");
        }

        sc.close();
    }
}