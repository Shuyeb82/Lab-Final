class Employee {
    double calculateSalary() {
        return 0.0;
    }
}

class FullTimeEmployee extends Employee {
    double calculateSalary() {
        return 50000.0;
    }
}

class PartTimeEmployee extends Employee {
    double calculateSalary() {
        return 20000.0;
    }
}

public class Salary {
    public static void main(String[] args) {

        Employee e;

        e = new FullTimeEmployee();
        System.out.println("Full Time Salary: " + e.calculateSalary());

        e = new PartTimeEmployee();
        System.out.println("Part Time Salary: " + e.calculateSalary());
    }
}