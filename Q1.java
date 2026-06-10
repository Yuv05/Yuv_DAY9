import java.util.*;
interface Notification {
    void send(String recipient);
}

class EmailNotification implements Notification {
    public void send(String recipient) {
        System.out.println("Email sent to " + recipient);
    }
}

class SMSNotification implements Notification {
    public void send(String recipient) {
        System.out.println("SMS sent to " + recipient);
    }
}

class PushNotification implements Notification {
    public void send(String recipient) {
        System.out.println("Push notification sent to " + recipient);
    }
}

public class Q1{
    public static void main(String[] args) {
        Notification n;

        n = new EmailNotification();
        n.send("user@gmail.com");

        n = new SMSNotification();
        n.send("9876543210");

        n = new PushNotification();
        n.send("Mobile App User");
    }
}