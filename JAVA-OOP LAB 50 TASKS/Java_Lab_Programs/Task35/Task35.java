public class Task35 {
    static int steps = 0;

    static int binarySearch(int[] a, int key) {
        steps = 0;
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            steps++;
            int mid = (low + high) / 2;
            if (a[mid] == key) {
                return mid;
            } else if (a[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    static int firstOccurrence(int[] a, int key) {
        steps = 0;
        int low = 0;
        int high = a.length - 1;
        int result = -1;
        while (low <= high) {
            steps++;
            int mid = (low + high) / 2;
            if (a[mid] == key) {
                result = mid;
                high = mid - 1;
            } else if (a[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9, 11, 13};
        int idx = binarySearch(a, 9);
        System.out.println("Found 9 at index " + idx + " in " + steps + " steps");
        int[] d = {1, 2, 2, 2, 3, 4, 4, 5};
        idx = binarySearch(d, 2);
        System.out.println("Normal search for 2: index " + idx);
        idx = firstOccurrence(d, 2);
        System.out.println("First occurrence of 2: index " + idx + " in " + steps + " steps");
        System.out.println("Search 8: " + binarySearch(a, 8));
    }
}
