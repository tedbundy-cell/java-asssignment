abstract class Notification {
    private String recipient;

    public Notification(String recipient) {
        if (recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("Recipient cannot be empty!");
        }
        this.recipient = recipient;
    }

    public String getRecipient() { return recipient; }

    public abstract void send();
}

class EmailNotification extends Notification {
    public EmailNotification(String recipient) { super(recipient); }

    @Override
    public void send() {
        System.out.println("Sending Email to " + getRecipient());
    }
}

class SMSNotification extends Notification {
    public SMSNotification(String recipient) { super(recipient); }

    @Override
    public void send() {
        System.out.println("Sending SMS to " + getRecipient());
    }
}

class PushNotification extends Notification {
    public PushNotification(String recipient) { super(recipient); }

    @Override
    public void send() {
        System.out.println("Sending Push Notification to " + getRecipient());
    }
}

public class NotificationSys {
    public static void main(String[] args) {
        try {
            Notification n1 = new EmailNotification("alice@example.com");
            Notification n2 = new SMSNotification("9876543210");
            Notification n3 = new PushNotification("AliceDevice");

            n1.send();
            n2.send();
            n3.send();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

