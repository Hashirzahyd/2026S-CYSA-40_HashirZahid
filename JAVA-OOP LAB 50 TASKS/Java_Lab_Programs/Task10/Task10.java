import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        int vowels = 0, consonants = 0, digits = 0, others = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            } else if (c >= 'a' && c <= 'z') {
                consonants++;
            } else if (c >= '0' && c <= '9') {
                digits++;
            } else {
                others++;
            }
        }
        System.out.println("Vowels=" + vowels + " Consonants=" + consonants + " Digits=" + digits + " Others=" + others);
    }
}
