package lab06;

import java.util.ArrayList;
import java.util.List;

interface Notification {
    void sendMessage(String message);
}

class EmailNotification implements Notification {
    @Override
    public void sendMessage(String message) {
        System.out.println("EMAIL: " + message);
    }
}

class SMSNotification implements Notification {
    @Override
    public void sendMessage(String message) {
        System.out.println("SMS: " + message);
    }
}

class PushNotification implements Notification {
    @Override
    public void sendMessage(String message) {
        System.out.println("PUSH: " + message);
    }
}

public class Exercise06Demo {
    public static void main(String[] args) {
        List<Notification> channels = new ArrayList<>();
        channels.add(new EmailNotification());
        channels.add(new SMSNotification());
        channels.add(new PushNotification());

        String text = "Lab due Friday";
        for (Notification channel : channels) {
            channel.sendMessage(text);
        }
    }
}