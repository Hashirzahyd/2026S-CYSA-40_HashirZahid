import java.util.Scanner;

public class Task07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n < 0) {
            n = -n;
        }
        while (n >= 10) {
            int sum = 0;
            int temp = n;
            while (temp > 0) {
                sum = sum + temp % 10;
                temp = temp / 10;
            }
            n = sum;
            System.out.println("Sum of digits = " + n);
        }
        System.out.println("Single digit result: " + n);
    }
}
