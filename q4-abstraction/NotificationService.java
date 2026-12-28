// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            try {
                java.lang.reflect.Method sendMethod = n.getClass().getMethod("send");
                System.out.println(sendMethod.invoke(n));
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Notification type does not support send(): " + n.getClass().getName(), e);
            }
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable) {
                Schedulable s = (Schedulable) n;
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
