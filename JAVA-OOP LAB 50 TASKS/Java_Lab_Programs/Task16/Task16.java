import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter odd n: ");
        int n = sc.nextInt();
        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            int d = (i <= mid) ? i : n - 1 - i;
            for (int s = 0; s < mid - d; s++) {
                System.out.print(" ");
            }
            System.out.print("*");
            if (d > 0) {
                for (int s = 0; s < 2 * d - 1; s++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
