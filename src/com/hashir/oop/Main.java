package com.hashir.oop;

/**
 * Small demo that exercises every class in this package.
 * Run it with: {@code java -cp target/classes com.hashir.oop.Main}
 */
public class Main {

    public static void main(String[] args) {
        // Encapsulation (Week 3-4)
        Student student = new Student("Hashir Zahid", 19, "2026(S)-CYS-40");
        System.out.println(student);

        // Association (Week 5-6)
        Teacher teacher = new Teacher(student);
        System.out.println("Teacher's student: " + teacher.describeStudent());

        // Composition and aggregation (Week 5)
        Car composed = new Car();
        System.out.println(composed.drive());
        Engine sharedEngine = new Engine();
        Car aggregated = new Car(sharedEngine);
        aggregated.drive();
        System.out.println("Shared engine running: " + sharedEngine.isRunning());

        // Marksheet (Week 4)
        Marksheet sheet = new Marksheet(41, new String[]{"Maths", "English", "Science", "Urdu"});
        sheet.setMarks(0, 80);
        sheet.setMarks(1, 75);
        sheet.setMarks(2, 90);
        sheet.setMarks(3, 70);
        System.out.print(sheet.display());
        System.out.printf("Total: %d  Percentage: %.2f%%%n", sheet.getTotal(), sheet.getPercentage());

        // Time conversion and array stepping (Week 2)
        int minutes = 135;
        System.out.println(minutes + " minutes = " + TimeConverter.totalHours(minutes)
                + " hours " + TimeConverter.remainingMinutes(minutes) + " minutes");
        int[] data = {2, 4, 5, 3, 6, 32, 78, 6, 54, 9, 8, 12};
        System.out.println("Every 2nd value from index 1 to 9: "
                + java.util.Arrays.toString(ArrayStepper.sliceInclusive(data, 1, 9, 2)));
    }
}
