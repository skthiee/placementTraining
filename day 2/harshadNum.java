import java.util.Scanner;
public class harshadNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int temp = n;
        while(n>0){
            int d = n%10;
            sum = sum+d;
            n = n/10;

        }
        if(sum != 0 && temp % sum ==0)
            System.out.println("harshad num");
        else
            System.out.println(" not a harshad num");
    }
}
