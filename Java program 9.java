//9. A car manufacturing company models a Car class that internally contains an Engine as a static nested class, since the engine specification does not depend on a specific car object. Write a Java program to implement this.//
class Car {

    static class Engine {

        void specification() {
            System.out.println("Engine: 1500 CC Petrol");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Car.Engine e = new Car.Engine();

        e.specification();
    }
}