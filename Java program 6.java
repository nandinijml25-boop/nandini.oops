//6. An e-commerce cart system calculates the total bill using a method calculateTotal()that should work whether the customer buys a single item, multiple items of the same type, or applies a discount. Write a Java program demonstrating method overloading for this scenario.//
class Cart {

    void calculateTotal(double price) {
        System.out.println("Total = " + price);
    }

    void calculateTotal(double price, int quantity) {
        System.out.println("Total = " + (price * quantity));
    }

    void calculateTotal(double price, int quantity, double discount) {
        double total = (price * quantity) - discount;
        System.out.println("Total after Discount = " + total);
    }
}

public class Main {
    public static void main(String[] args) {

        Cart c = new Cart();

        c.calculateTotal(500);

        c.calculateTotal(500, 3);

        c.calculateTotal(500, 3, 200);
    }
}