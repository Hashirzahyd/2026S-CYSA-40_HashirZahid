public class Task36 {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int bestStart = 0;
        int bestLen = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[256];
            int j = i;
            while (j < s.length() && !seen[s.charAt(j)]) {
                seen[s.charAt(j)] = true;
                j++;
            }
            if (j - i > bestLen) {
                bestLen = j - i;
                bestStart = i;
            }
        }
        System.out.println("Substring: " + s.substring(bestStart, bestStart + bestLen));
        System.out.println("Length: " + bestLen);
    }
}
