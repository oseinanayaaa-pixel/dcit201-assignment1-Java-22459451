// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(sendNotification(n));
            total += n.getCost();
        }
        return total;
    }

    private String sendNotification(Notification notification) {
        try {
            Object result = notification.getClass().getMethod("send").invoke(notification);
            return result == null ? "" : result.toString();
        } catch (ReflectiveOperationException | SecurityException e) {
            throw new IllegalStateException("Notification type does not provide a callable send() method", e);
        }
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}

