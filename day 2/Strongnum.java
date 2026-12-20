import java.util.Scanner;
public class Strongnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int sum =0;
        while(n > 0){
            int d = n% 10;
            int fact = 1;
            for(int i =1;i<=d;i++){
                fact = fact*i;

            }

            sum = sum+fact;
            n=n/10;


        }
        if(sum == temp)
            System.err.println("strong num");
        else
            System.out.println("not a strong number");
    }
}
