package Creational.Factory.Assignment.que1;

interface Notification {
    public void send();
}

class EmailNotification implements Notification {
    public void send(){
        System.out.println("Email Notification");
    }
}

class SMSNotification implements Notification {
    public void send(){
        System.out.println("SMS Notification");
    }
}

class PushNotification implements Notification {
    public void send(){
        System.out.println("Push Notification");
    }
}

class NotificationFactory {
    public static Notification getNotification(String type) {
        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            case "push":
                return new PushNotification();
                default:
                    throw new IllegalArgumentException("Invalid notification type");
        }
    }
}


public class NotificationSystem{
    public static void main(String[] args) {
        Notification n1 = NotificationFactory.getNotification("email");
        n1.send();
    }
}