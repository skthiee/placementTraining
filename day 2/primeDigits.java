import java.util.Scanner;

public class primeDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        while(n>0){
            int digit = n%10;
            rev = rev*10 + digit;
            n = n/10;

            
        }
        
        while(rev>0){
            int d = rev % 10;
            if(d == 2 || d == 3 || d == 5 || d == 7)
                System.out.println(d + " ");
            rev = rev/10;
        }

    }
}
