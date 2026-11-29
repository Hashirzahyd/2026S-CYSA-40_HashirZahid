class Counter {
    static int totalObjects = 0;
    int count = 0;

    Counter() {
        totalObjects++;
    }

    void increment() {
        count++;
    }
}

public class Task08 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        for (int i = 0; i < 2; i++) c1.increment();
        for (int i = 0; i < 5; i++) c2.increment();
        for (int i = 0; i < 1; i++) c3.increment();
        System.out.println("c1 count = " + c1.count);
        System.out.println("c2 count = " + c2.count);
        System.out.println("c3 count = " + c3.count);
        System.out.println("Total objects created = " + Counter.totalObjects);
    }
}
