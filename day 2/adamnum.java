import java.util.Scanner;
public class adamnum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sq1 = n*n;
        int revn = 0;
        while(n>0){
            int digit = n%10;
            revn = revn*10+digit;
            n=n/10;
        }
        int sq2 = revn*revn;
        int revsq2 = 0;
        while(sq2>0){
            int d = sq2%10;
            revsq2 = revsq2*10+d;
            sq2 = sq2/10;
        }
        if(sq1 == revsq2)
            System.out.println("adam num");
        else
            System.out.println("not adam");
       
    }
}

