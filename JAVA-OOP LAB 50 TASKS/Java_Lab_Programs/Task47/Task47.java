class Pair<K, V> {
    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }
}

class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }

    public String toString() {
        return name + "(" + marks + ")";
    }
}

public class Task47 {
    static <T extends Comparable<T>> T max(T[] arr) {
        T best = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(best) > 0) {
                best = arr[i];
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Ali", 21);
        System.out.println(p.getKey() + " -> " + p.getValue());
        Integer[] nums = {4, 19, 7, 12};
        String[] words = {"apple", "pear", "banana"};
        Student[] studs = {new Student("Ali", 80), new Student("Sara", 92), new Student("Omar", 65)};
        System.out.println("Max Integer: " + max(nums));
        System.out.println("Max String: " + max(words));
        System.out.println("Max Student: " + max(studs));
    }
}
