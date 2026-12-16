public class decimaltobinary {
    public static void main(String[] args) {
        int n = 10;
        int[] arr = new int[32];
        int i = 0;

        while (n > 0) {
            arr[i] = n % 2;
            n = n / 2;
            i++;
        }

        System.out.print("Binary: ");
        for (int j = i - 1; j >= 0; j--) {
            System.out.print(arr[j]);
        }
    }
}