public class Task46 {
    static void kadane(int[] a) {
        int current = a[0];
        int max = a[0];
        int tempStart = 0;
        int start = 0;
        int end = 0;
        for (int i = 1; i < a.length; i++) {
            if (current < 0) {
                current = a[i];
                tempStart = i;
            } else {
                current = current + a[i];
            }
            if (current > max) {
                max = current;
                start = tempStart;
                end = i;
            }
        }
        System.out.println("Max sum = " + max + " (index " + start + " to " + end + ")");
    }

    public static void main(String[] args) {
        kadane(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4});
        kadane(new int[]{-8, -3, -6, -2, -5});
        kadane(new int[]{5});
    }
}
