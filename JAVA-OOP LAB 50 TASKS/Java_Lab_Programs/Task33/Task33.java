public class Task33 {
    static void permute(String prefix, String rest) {
        if (rest.length() == 0) {
            System.out.println(prefix);
            return;
        }
        for (int i = 0; i < rest.length(); i++) {
            String next = prefix + rest.charAt(i);
            String left = rest.substring(0, i) + rest.substring(i + 1);
            permute(next, left);
        }
    }

    public static void main(String[] args) {
        permute("", "ABC");
    }
}
