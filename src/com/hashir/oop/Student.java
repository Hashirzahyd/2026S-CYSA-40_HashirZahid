package com.hashir.oop;

/**
 * A student with private fields and validated getters/setters.
 * Demonstrates encapsulation and constructors (Week 3 and Week 4 labs).
 */
public class Student {

    private String name;
    private int age;
    private String roll;

    public Student(String name, int age, String roll) {
        setName(name);
        setAge(age);
        setRoll(roll);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive: " + age);
        }
        this.age = age;
    }

    public String getRoll() {
        return roll;
    }

    public void setRoll(String roll) {
        if (roll == null || roll.isBlank()) {
            throw new IllegalArgumentException("Roll number cannot be empty");
        }
        this.roll = roll;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", roll='" + roll + "'}";
    }
}
