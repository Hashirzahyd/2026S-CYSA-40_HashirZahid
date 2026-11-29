class Student {
    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    double average() {
        int sum = 0;
        for (int m : marks) {
            sum = sum + m;
        }
        return (double) sum / marks.length;
    }

    String grade() {
        double avg = average();
        if (avg >= 85) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 50) return "C";
        else return "F";
    }
}

public class Task17 {
    public static void main(String[] args) {
        Student[] list = new Student[3];
        list[0] = new Student("Ali", new int[]{80, 90, 85});
        list[1] = new Student("Sara", new int[]{95, 92, 98});
        list[2] = new Student("Omar", new int[]{60, 55, 70});
        Student topper = list[0];
        for (int i = 0; i < list.length; i++) {
            System.out.println(list[i].name + " avg=" + list[i].average() + " grade=" + list[i].grade());
            if (list[i].average() > topper.average()) {
                topper = list[i];
            }
        }
        System.out.println("Topper: " + topper.name);
    }
}
