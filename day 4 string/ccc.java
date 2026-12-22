public class ccc {
    public static void main(String[] args) {
        String s1 = "abcd";
        String s2 = "cdab";
        System.out.print("Input: " + s1 + ", " + s2 + "\n");

        if (s1.length() == s2.length() && (s1 + s1).contains(s2)) {
            System.out.print("Rotation: Yes");
        } else {
            System.out.print("Rotation: No");
        }
    }
}
