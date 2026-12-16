import java.util.Scanner;

public class maxNums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt(); 

        // max of 2 nums
        int max2 = (a > b) ? a : b;
        System.out.println(max2);

        // max of 3 nums (2. Removed the extra 'a :')
        int max3 = (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
        System.out.println(max3);

        // max of 4 nums
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        int n4 = sc.nextInt();

        int maxFirstTwo = (n1 > n2) ? n1 : n2;
        int maxSecondTwo = (n3 > n4) ? n3 : n4;
        int max4 = (maxFirstTwo > maxSecondTwo) ? maxFirstTwo : maxSecondTwo;
        
        System.out.println("Maximum: " + max4); // 3. Fixed 'println' typo & matched sample output
    }
}