package com.hashir.oop;

/**
 * A teacher associated with a {@link Student} (Week 5 Task 1 and Week 6
 * association labs). The teacher only holds a reference; the student can
 * exist without the teacher.
 */
public class Teacher {

    private Student student;

    public Teacher(Student student) {
        this.student = student;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    /** Describes the associated student, or says there is none. */
    public String describeStudent() {
        return student == null ? "No student assigned" : student.toString();
    }
}
