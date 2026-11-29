/**
 * Week 6 - Task 4: Association between two classes.
 *
 * A Tech (teacher) object holds a reference to a Student and displays it.
 * Student's toString() controls how it is printed.
 */
public class Task4 {

    static class Student {
        String name;
        String reg = "2026-CYS-40";

        @Override
        public String toString() {
            return "Student [Name: " + name + ", Reg_No: " + reg + "]";
        }
    }

    static class Tech {
        Student s;

        void display() {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        Student nam = new Student();
        nam.name = "Hashir";
        Tech t = new Tech();
        t.s = nam;
        t.display();
    }
}
