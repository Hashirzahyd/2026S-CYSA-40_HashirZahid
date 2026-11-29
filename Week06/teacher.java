/**
 * Week 6 - teacher that is associated with a student (passed in the constructor).
 */
public class teacher {
    student s;

    public teacher(student s) {
        this.s = s;
    }

    void display() {
        System.out.println(s);
    }
}
