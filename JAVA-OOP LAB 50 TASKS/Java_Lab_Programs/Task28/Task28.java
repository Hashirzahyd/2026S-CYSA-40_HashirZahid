public class Task28 {
    static String compress(String s) {
        if (s.length() == 0) return "";
        String result = "";
        int count = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                result = result + s.charAt(i - 1) + count;
                count = 1;
            }
        }
        result = result + s.charAt(s.length() - 1) + count;
        return result;
    }

    static String decompress(String s) {
        String result = "";
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);
            i++;
            int num = 0;
            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                num = num * 10 + (s.charAt(i) - '0');
                i++;
            }
            for (int k = 0; k < num; k++) {
                result = result + ch;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String c = compress("aaabbc");
        System.out.println("Compressed: " + c);
        System.out.println("Decompressed: " + decompress(c));
        System.out.println("Empty: [" + compress("") + "]");
    }
}
