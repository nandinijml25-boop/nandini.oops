//4. A banking application needs to transfer money between two Account objects by passing one account object as a parameter to a method in another account object. Write a Java program to implement this transfer, checking for sufficient balance.//
class Account {
    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void transfer(Account receiver, double amount) {
        if (balance >= amount) {
            balance -= amount;
            receiver.balance += amount;
            System.out.println("Transfer Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void display() {
        System.out.println(name + " Balance = " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Account a1 = new Account("Rahul", 10000);
        Account a2 = new Account("Amit", 5000);

        a1.transfer(a2, 3000);

        a1.display();
        a2.display();
    }
}