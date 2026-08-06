//11. A login system stores a user's password as a private variable and provides a public method checkPassword() that returns true/false without ever exposing the actual password value. Write a Java program to implement this using encapsulation.//
class User {

    private String password = "admin123";

    public boolean checkPassword(String pass) {

        return password.equals(pass);
    }
}

public class Main {

    public static void main(String[] args) {

        User u = new User();

        System.out.println(u.checkPassword("admin123"));

        System.out.println(u.checkPassword("abcd"));
    }
}