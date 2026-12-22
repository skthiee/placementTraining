public class countwords {
    public static void main(String[] args) {
        String s = "Java is very easy to learn";
        System.out.print("Input: " + s + "\n");

        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ' && (i == 0 || s.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        System.out.print("Word count: " + count);
    }
}