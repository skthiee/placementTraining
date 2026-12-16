import java.util.Scanner;

public class validtime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        String[] parts = input.split(":");

        if (parts.length != 2) {
            System.out.println("Invalid Time");
            return; // 1. Stop execution so it doesn't crash on parts[1]
        }

        int hrs = Integer.parseInt(parts[0]);
        int min = Integer.parseInt(parts[1]); // 2. Capital 'I' in parseInt

        // 3. Match the variable names (hrs and min)
        if ((hrs >= 0 && hrs <= 23) && (min >= 0 && min <= 59)) {
            System.out.println("Valid Time");
        } else {
            System.out.println("Invalid Time");
        }
    }
} // 4. Added missing closing brace for the class