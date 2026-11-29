public class Task44 {
    static int N = 6;
    static int[] queen = new int[N];
    static int solutions = 0;

    static boolean isSafe(int row, int col) {
        for (int r = 0; r < row; r++) {
            int c = queen[r];
            if (c == col) return false;
            if (Math.abs(c - col) == Math.abs(r - row)) return false;
        }
        return true;
    }

    static void printBoard() {
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                System.out.print(queen[r] == c ? "Q " : ". ");
            }
            System.out.println();
        }
    }

    static void solve(int row) {
        if (row == N) {
            solutions++;
            if (solutions == 1) {
                printBoard();
            }
            return;
        }
        for (int col = 0; col < N; col++) {
            if (isSafe(row, col)) {
                queen[row] = col;
                solve(row + 1);
            }
        }
    }

    public static void main(String[] args) {
        solve(0);
        System.out.println("Total solutions for N=6: " + solutions);
    }
}
