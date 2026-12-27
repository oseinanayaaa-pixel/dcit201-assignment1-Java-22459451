// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // valid cases
        service.add(new SmsNotification("0241234567", "Exam starts at 9am."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results have been released on the student portal."));
        service.add(new PushNotification("tok_abc12345", "Lecture cancelled."));
        service.add(new SmsNotification("0201234567", "a".repeat(161))); // costs 2 units

        // failing cases
        service.add(new SmsNotification("12345", "Bad number"));
        service.add(new EmailNotification("ama.ug@edu", "Bad email"));
        service.add(new PushNotification("tok_1", "Token too short"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println();
        service.scheduleAll("2027-01-10 08:00");
    }
}

abstract class Notification {
    protected final String recipient;
    protected final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public abstract boolean isValid();
    public abstract double getCost();
    public abstract String getType();

    public void send() {
        System.out.println("Sending " + getType() + " notification to " + recipient + ": " + message);
    }

    public void schedule(String dateTime) {
        System.out.println("Scheduled " + getType() + " notification to " + recipient + " for " + dateTime);
    }
}

class SmsNotification extends Notification {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean isValid() {
        return recipient != null && recipient.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int units = message == null ? 0 : (message.length() + 159) / 160;
        return units * 0.15;
    }

    @Override
    public String getType() {
        return "SMS";
    }
}

class EmailNotification extends Notification {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean isValid() {
        return recipient != null
                && recipient.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    }

    @Override
    public double getCost() {
        return 0.10;
    }

    @Override
    public String getType() {
        return "Email";
    }
}

class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean isValid() {
        return recipient != null && recipient.startsWith("tok_") && recipient.length() >= 10;
    }

    @Override
    public double getCost() {
        return 0.05;
    }

    @Override
    public String getType() {
        return "Push";
    }
}

class NotificationService {
    private final java.util.ArrayList<Notification> notifications = new java.util.ArrayList<>();

    public void add(Notification notification) {
        if (notification == null || !notification.isValid()) {
            String type = notification == null ? "Notification" : notification.getType();
            System.out.println(type + " notification rejected: invalid recipient.");
            return;
        }
        notifications.add(notification);
    }

    public double sendAll() {
        double total = 0.0;
        for (Notification notification : notifications) {
            notification.send();
            total += notification.getCost();
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            notification.schedule(dateTime);
        }
    }
}