public class Task26 {
    static boolean isArmstrong(int n) {
        int digits = 0;
        int t = n;
        while (t > 0) {
            digits++;
            t = t / 10;
        }
        int sum = 0;
        t = n;
        while (t > 0) {
            int d = t % 10;
            int power = 1;
            for (int k = 0; k < digits; k++) {
                power = power * d;
            }
            sum = sum + power;
            t = t / 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        for (int n = 1; n <= 1000; n++) {
            if (isArmstrong(n)) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }
}
