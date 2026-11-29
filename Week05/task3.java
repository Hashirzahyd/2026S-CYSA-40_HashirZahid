/**
 * Week 5 - Task 3: Composition.
 *
 * The Car creates its own Engine inside its constructor, so the engine
 * cannot exist without the car (strong "part-of" relationship).
 * Compare with task2.java (aggregation), where the engine is passed in.
 */
public class task3 {

    static class engine {
        public void start() {
            System.out.println("Hollyyyyyyyyyy Molyyyyyyyyyyy!!!");
        }
    }

    static class car {
        private final engine s1;

        public car() {
            this.s1 = new engine();
        }

        public void drive() {
            s1.start();
            System.out.println("Car's Driving");
        }
    }

    public static void main(String[] args) {
        car d = new car();
        d.drive();
    }
}
