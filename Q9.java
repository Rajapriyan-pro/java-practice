
abstract class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    abstract void send();

    abstract Notification copy();
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String r, String m,
                      String subject, boolean attachment) {

        super(r, m);

        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        System.out.println("Recipient: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + attachment);
    }

    Notification copy() {
        return new EmailNotification(this);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String r, String m,
                    String phone, int limit) {

        super(r, m);

        phoneNumber = phone;
        characterLimit = limit;
    }

    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        phoneNumber = s.phoneNumber;
        characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\nSMS NOTIFICATION");
        System.out.println("Phone: " + phoneNumber);

        if (message.length() > characterLimit) {
            System.out.println(
                "Message: " + message.substring(0, characterLimit)
            );
        } else {
            System.out.println("Message: " + message);
        }
    }

    Notification copy() {
        return new SMSNotification(this);
    }
}

class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String r, String m,
                     String deviceID, String priority) {

        super(r, m);

        this.deviceID = deviceID;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        deviceID = p.deviceID;
        priority = p.priority;
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        System.out.println("Recipient: " + recipient);
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }

    Notification copy() {
        return new PushNotification(this);
    }
}

public class Q9 {
    public static void main(String[] args) {

        String msg = "Your order has been shipped successfully";

        Notification email = new EmailNotification(
            "Arun", msg, "Order Update", true
        );

        Notification sms = new SMSNotification(
            "Arun", msg, "9876543210", 20
        );

        Notification push = new PushNotification(
            "Arun", msg, "DEVICE101", "High"
        );

        System.out.println("Original Notifications");

        email.send();
        sms.send();
        push.send();

        System.out.println("\nCopied Notifications");

        Notification emailCopy = email.copy();
        Notification smsCopy = sms.copy();
        Notification pushCopy = push.copy();

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
