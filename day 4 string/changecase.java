public class changecase {
    public static void main(String[] args) {
        String s = "Hello World";
        System.out.print("Input: " + s + "\nOutput: ");

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') {
                System.out.print((char) (c - 32));
            } else if (c >= 'A' && c <= 'Z') {
                System.out.print((char) (c + 32));
            } else {
                System.out.print(c);
            }
        }
    }
}