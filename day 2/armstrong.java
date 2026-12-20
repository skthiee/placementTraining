import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n, digits = 0,sum = 0;
        while(temp > 0){
            digits++;
            temp = temp/10;

        }
        temp = n;
        while(temp>0){
            int d = temp%10;
            sum += (int) Math.pow(d,digits);
            temp = temp/10;
        }
        if(sum == n)
            System.out.println("Armstrong");
        else
            System.out.println("not a armstrong");
        
    }
}
