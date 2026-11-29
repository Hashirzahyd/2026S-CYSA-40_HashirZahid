class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton() {
        System.out.println("LazySingleton object created");
    }

    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}

class SafeSingleton {
    private static SafeSingleton instance;

    private SafeSingleton() {
        System.out.println("SafeSingleton object created");
    }

    public static synchronized SafeSingleton getInstance() {
        if (instance == null) {
            instance = new SafeSingleton();
        }
        return instance;
    }
}

public class Task43 {
    public static void main(String[] args) {
        LazySingleton[] s = new LazySingleton[5];
        for (int i = 0; i < 5; i++) {
            s[i] = LazySingleton.getInstance();
        }
        boolean same = true;
        for (int i = 1; i < 5; i++) {
            if (s[i] != s[0]) same = false;
        }
        System.out.println("All 5 references are the same object: " + same);
        SafeSingleton t1 = SafeSingleton.getInstance();
        SafeSingleton t2 = SafeSingleton.getInstance();
        System.out.println("Safe version same object: " + (t1 == t2));
    }
}
