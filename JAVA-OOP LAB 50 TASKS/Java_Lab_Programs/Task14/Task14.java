public class Task14 {
    public static void main(String[] args) {
        int[] a = {12, 45, 7, 45, 30, 9, 45, 22, 1, 18};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second && x != first) {
                second = x;
            }
        }
        if (second == Integer.MIN_VALUE) {
            System.out.println("No second largest value");
        } else {
            System.out.println("Largest = " + first);
            System.out.println("Second largest = " + second);
        }
    }
}
