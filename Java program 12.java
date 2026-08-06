//12. A company wants employee salaries to only be increased (never decreased) through a public method, with the actual salary variable kept private. Write a Java program for a class Employee implementing this validation logic solve all the codes using oops using java//
class Employee {

    private double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    public void increaseSalary(double amount) {

        if (amount > 0) {
            salary += amount;
            System.out.println("Salary Increased");
        } else {
            System.out.println("Salary Cannot Be Decreased");
        }
    }

    public void display() {
        System.out.println("Salary = " + salary);
    }
}

public class Main {

    public static void main(String[] args) {

        Employee e = new Employee(50000);

        e.display();

        e.increaseSalary(5000);

        e.display();

        e.increaseSalary(-3000);
    }
}