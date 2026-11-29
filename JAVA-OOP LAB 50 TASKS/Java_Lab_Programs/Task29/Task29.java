class Employee {
    String name;
    double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return super.calculateSalary() + bonus;
    }
}

public class Task29 {
    public static void main(String[] args) {
        Employee[] list = new Employee[3];
        list[0] = new Employee("Ali", 50000);
        list[1] = new Manager("Sara", 80000, 20000);
        list[2] = new Employee("Omar", 45000);
        for (Employee e : list) {
            System.out.println(e.name + " salary = " + e.calculateSalary());
        }
    }
}
