//7. A payroll system needs a method to calculate bonus for an individual employee (instance-specific) and another method to calculate the company-wide tax slab (same for all employees). Write a Java program for a class Employee demonstrating instance and static methods for this.//
class Employee {

    double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    void calculateBonus() {
        System.out.println("Bonus = " + salary * 0.10);
    }

    static void companyTax() {
        System.out.println("Company Tax Slab = 10%");
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e = new Employee(50000);

        e.calculateBonus();

        Employee.companyTax();
    }
}