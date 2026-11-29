import java.util.Scanner;

public class Task23 {
    static String toBinaryLoop(int n) {
        if (n == 0) return "0";
        String result = "";
        while (n > 0) {
            result = (n % 2) + result;
            n = n / 2;
        }
        return result;
    }

    static String toBinaryRec(int n) {
        if (n == 0) return "";
        return toBinaryRec(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        System.out.println("Loop: " + toBinaryLoop(n));
        String r = toBinaryRec(n);
        if (n == 0) r = "0";
        System.out.println("Recursion: " + r);
    }
}
