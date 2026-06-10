import java.util.*;
interface Payment {
    void processPayment(double amount);
}

class UPI implements Payment {
    public void processPayment(double amount) {
        System.out.println("UPI Payment: ₹" + amount);
    }
}

class CreditCard implements Payment {
    public void processPayment(double amount) {
        System.out.println("Credit Card Payment: ₹" + amount);
    }
}

class Wallet implements Payment {
    public void processPayment(double amount) {
        System.out.println("Wallet Payment: ₹" + amount);
    }
}

public class Q4{
    public static void main(String[] args) {
        Payment p = new UPI();
        p.processPayment(1000);
    }
}