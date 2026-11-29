public class Task48 {
    static boolean isValid(int[][] g) {
        for (int r = 0; r < 9; r++) {
            boolean[] seen = new boolean[10];
            for (int c = 0; c < 9; c++) {
                int v = g[r][c];
                if (v < 1 || v > 9 || seen[v]) return false;
                seen[v] = true;
            }
        }
        for (int c = 0; c < 9; c++) {
            boolean[] seen = new boolean[10];
            for (int r = 0; r < 9; r++) {
                int v = g[r][c];
                if (v < 1 || v > 9 || seen[v]) return false;
                seen[v] = true;
            }
        }
        for (int box = 0; box < 9; box++) {
            boolean[] seen = new boolean[10];
            for (int k = 0; k < 9; k++) {
                int r = 3 * (box / 3) + k / 3;
                int c = 3 * (box % 3) + k % 3;
                int v = g[r][c];
                if (v < 1 || v > 9 || seen[v]) return false;
                seen[v] = true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] g = {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        System.out.println("Valid grid: " + isValid(g));
        g[0][0] = 3;
        System.out.println("After change: " + isValid(g));
    }
}
