public class Task21 {
    static int count = 0;

    static long power(long x, int n) {
        if (n == 0) {
            return 1;
        }
        if (n == 1) {
            return x;
        }
        long half = power(x, n / 2);
        long result = half * half;
        count++;
        if (n % 2 == 1) {
            result = result * x;
            count++;
        }
        return result;
    }

    public static void main(String[] args) {
        long answer = power(2, 30);
        System.out.println("2^30 = " + answer);
        System.out.println("Multiplications used = " + count);
    }
}
