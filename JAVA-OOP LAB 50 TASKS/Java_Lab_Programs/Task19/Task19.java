public class Task19 {
    public static void main(String[] args) {
        int[] a = {4, 5, 4, 2, 5, 7, 2, 9};
        int[] result = new int[a.length];
        int size = 0;
        for (int i = 0; i < a.length; i++) {
            boolean found = false;
            for (int j = 0; j < size; j++) {
                if (result[j] == a[i]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                result[size] = a[i];
                size++;
            }
        }
        for (int i = 0; i < size; i++) {
            System.out.print(result[i] + " ");
        }
        System.out.println();
    }
}
