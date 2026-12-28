// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationTest {

    static abstract class Notification {
        protected final String recipient;
        protected final String message;

        protected Notification(String recipient, String message) {
            this.recipient = recipient;
            this.message = message;
        }

        abstract boolean isValidRecipient();

        public double send() {
            if (!isValidRecipient()) {
                System.out.println("Invalid recipient: " + recipient);
                return 0.0;
            }
            return getCost();
        }

        public void schedule(String dateTime) {
            if (!isValidRecipient()) {
                System.out.println("Invalid recipient: " + recipient);
                return;
            }
            System.out.println("Scheduled for " + dateTime + " to " + recipient);
        }

        protected abstract double getCost();
    }

    static class SmsNotification extends Notification {
        SmsNotification(String recipient, String message) {
            super(recipient, message);
        }

        @Override
        boolean isValidRecipient() {
            return recipient != null && recipient.matches("0\\d{9}");
        }

        @Override
        protected double getCost() {
            int parts = (message == null || message.isEmpty())
                    ? 1
                    : (int) Math.ceil(message.length() / 160.0);
            return parts * 0.15;
        }
    }

    static class EmailNotification extends Notification {
        EmailNotification(String recipient, String message) {
            super(recipient, message);
        }

        @Override
        boolean isValidRecipient() {
            return recipient != null
                    && recipient.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        }

        @Override
        protected double getCost() {
            return 0.10;
        }
    }

    static class PushNotification extends Notification {
        PushNotification(String recipient, String message) {
            super(recipient, message);
        }

        @Override
        boolean isValidRecipient() {
            return recipient != null && recipient.matches("tok_[A-Za-z0-9]{6,}");
        }

        @Override
        protected double getCost() {
            return 0.05;
        }
    }

    static class NotificationService {
        private final List<Notification> notifications = new ArrayList<>();

        void add(Notification notification) {
            notifications.add(notification);
        }

        double sendAll() {
            double total = 0.0;
            for (Notification notification : notifications) {
                total += notification.send();
            }
            return total;
        }

        void scheduleAll(String dateTime) {
            for (Notification notification : notifications) {
                notification.schedule(dateTime);
            }
        }
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String notice = "Lectures resume on Monday. Check your timetable.";

        // valid notifications, one of each type
        service.add(new SmsNotification("0241234567", notice));
        service.add(new EmailNotification("ama@st.ug.edu.gh", notice));
        service.add(new PushNotification("tok_abc12345", notice));

        // failing cases: invalid recipients
        service.add(new SmsNotification("12345", notice));
        service.add(new EmailNotification("ama.ug@edu", notice));
        service.add(new PushNotification("tok_1", notice));

        // 170 characters, so charged as 2 SMS parts
        service.add(new SmsNotification("0201234567", "a".repeat(170)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-10 08:00");
    }
}
