public class Task30 {
    public static void main(String[] args) {
        int[] a = {3, 7, 1, 2, 8, 4, 5, 10, 6};
        int n = a.length + 1;
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int x : a) {
            actual = actual + x;
        }
        int missing = expected - actual;
        System.out.println("Missing number = " + missing);
    }
}
