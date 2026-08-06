//5. A ride-sharing app assigns the same driver object to two different trip bookings. Write a Java program to demonstrate that changing the driver's status (available/busy) through one booking reference reflects in the other.//
class Driver {
    String name;
    String status;

    Driver(String name, String status) {
        this.name = name;
        this.status = status;
    }
}

class Booking {
    Driver driver;

    Booking(Driver driver) {
        this.driver = driver;
    }

    void show() {
        System.out.println(driver.name + " : " + driver.status);
    }
}

public class Main {
    public static void main(String[] args) {

        Driver d = new Driver("Ramesh", "Available");

        Booking b1 = new Booking(d);
        Booking b2 = new Booking(d);

        b1.driver.status = "Busy";

        b1.show();
        b2.show();
    }
}