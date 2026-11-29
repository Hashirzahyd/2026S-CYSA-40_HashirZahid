/**
 * Week 6 - runs the student/teacher association.
 * Compile together with student.java and teacher.java.
 */
public class test {
    public static void main(String[] args) {
        student a = new student();
        teacher b = new teacher(a);
        a.name = "Hashir";
        b.display();
    }
}
