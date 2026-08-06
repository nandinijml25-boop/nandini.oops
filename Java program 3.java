//3. A company initializes its tax rate only once when the program starts, regardless of how many Employee objects are created. Write a Java program using a static block to set this common tax rate.//
class Employee {
    static double taxRate;

    static {
        taxRate = 10.5;
        System.out.println("Tax rate initialized.");
    }

    Employee() {
        System.out.println("Employee Created");
    }

    void display() {
        System.out.println("Tax Rate = " + taxRate + "%");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee();

        e1.display();
        e2.display();
    }
}